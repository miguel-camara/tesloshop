import {
  ChangeDetectionStrategy,
  Component,
  computed,
  effect,
  inject,
  input,
  signal,
} from '@angular/core';
import { NO_IMAGE, resolveProductImageUrl } from '@products/pipes/product-image.pipe';
import { ImageCacheService } from '@shared/services/image-cache.service';

@Component({
  selector: 'product-image',
  changeDetection: ChangeDetectionStrategy.OnPush,
  host: {
    '[class]': 'hostClass()',
  },
  template: `
    @if (loading()) {
      <div
        class="skeleton absolute inset-0 z-10 h-full w-full rounded-none"
        aria-hidden="true"
      ></div>
    }

    @if (displaySrc(); as src) {
      <img
        [src]="src"
        [alt]="alt()"
        [class]="imgClass()"
        class="transition-opacity duration-300"
        [class.opacity-0]="loading()"
        [class.opacity-100]="!loading()"
      />
    }
  `,
})
export class ProductImage {
  private readonly imageCache = inject(ImageCacheService);

  /** Nombre de archivo, lista de imágenes del producto o URL ya resuelta */
  image = input.required<string | string[]>();
  alt = input('');
  imgClass = input('w-full h-full object-cover');
  containerClass = input('w-full h-full min-h-24');

  readonly displaySrc = signal<string | null>(null);
  readonly loading = signal(true);

  readonly hostClass = computed(
    () => `block relative overflow-hidden ${this.containerClass()}`,
  );

  private readonly resolvedUrl = computed(() => resolveProductImageUrl(this.image()));

  constructor() {
    effect((onCleanup) => {
      const url = this.resolvedUrl();
      let cancelled = false;

      this.loading.set(true);
      this.displaySrc.set(null);

      const sub = this.imageCache.resolve(url).subscribe({
        next: async (src) => {
          if (cancelled) return;

          try {
            const preload = new Image();
            preload.src = src;
            await preload.decode();
          } catch {
            // decode puede fallar; igual mostramos la URL
          }

          if (cancelled) return;

          this.displaySrc.set(src);
          this.loading.set(false);
        },
        error: () => {
          if (cancelled) return;
          this.displaySrc.set(NO_IMAGE);
          this.loading.set(false);
        },
      });

      onCleanup(() => {
        cancelled = true;
        sub.unsubscribe();
      });
    });
  }
}
