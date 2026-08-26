import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { catchError, finalize, map, Observable, of, shareReplay, tap } from 'rxjs';

const FALLBACK_IMAGE = './assets/images/no-image.jpg';

@Injectable({ providedIn: 'root' })
export class ImageCacheService {
  private readonly http = inject(HttpClient);

  /** URL original → object URL (blob) o ruta local */
  private readonly cache = new Map<string, string>();

  /** Peticiones en vuelo para no duplicar descargas */
  private readonly pending = new Map<string, Observable<string>>();

  has(url: string): boolean {
    return this.cache.has(url);
  }

  getCached(url: string): string | undefined {
    return this.cache.get(url);
  }

  /**
   * Devuelve una URL lista para `<img>` (blob en caché o fallback).
   * Las rutas locales y blob: no se vuelven a pedir al servidor.
   */
  resolve(url: string): Observable<string> {
    if (!url || this.isLocalOrBlob(url)) {
      return of(url || FALLBACK_IMAGE);
    }

    const cached = this.cache.get(url);
    if (cached) {
      return of(cached);
    }

    const inFlight = this.pending.get(url);
    if (inFlight) {
      return inFlight;
    }

    const request$ = this.http.get(url, { responseType: 'blob' }).pipe(
      map((blob) => {
        if (!blob.type.startsWith('image/')) {
          return FALLBACK_IMAGE;
        }
        return URL.createObjectURL(blob);
      }),
      tap((objectUrl) => {
        if (objectUrl !== FALLBACK_IMAGE) {
          this.cache.set(url, objectUrl);
        }
      }),
      catchError(() => {
        // Si el blob falla (CORS, auth, etc.), usa la URL directa y evita reintentos
        this.cache.set(url, url);
        return of(url);
      }),
      finalize(() => this.pending.delete(url)),
      shareReplay({ bufferSize: 1, refCount: false }),
    );

    this.pending.set(url, request$);
    return request$;
  }

  private isLocalOrBlob(url: string): boolean {
    return (
      url.startsWith('blob:') ||
      url.startsWith('data:') ||
      url.startsWith('./assets') ||
      url.startsWith('/assets') ||
      url.includes('no-image')
    );
  }
}
