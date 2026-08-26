import { Pipe, PipeTransform } from '@angular/core';
import { environment } from '@environment/environment';

const baseUrl = environment.baseUrl;
export const NO_IMAGE = './assets/images/no-image.jpg';

export function resolveProductImageUrl(value: string | string[] | null | undefined): string {
  if (value === null || value === undefined || !value) {
    return NO_IMAGE;
  }

  if (typeof value === 'string' && value.startsWith('blob:')) {
    return value;
  }

  if (typeof value === 'string') {
    return `${baseUrl}/files/product/${value}`;
  }

  const image = value.at(0);

  if (!image) {
    return NO_IMAGE;
  }

  return `${baseUrl}/files/product/${image}`;
}

@Pipe({
  name: 'productImage',
})
export class ProductImagePipe implements PipeTransform {
  transform(value: string | string[]): string {
    return resolveProductImageUrl(value);
  }
}
