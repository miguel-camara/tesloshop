import { SlicePipe } from '@angular/common';
import { Component, input } from '@angular/core';
import { RouterLink } from '@angular/router';
import { ProductImage } from '@products/components/product-image/product-image';
import { Product } from '@products/interfaces/product.interface';

@Component({
  selector: 'product-card',
  imports: [RouterLink, SlicePipe, ProductImage],
  templateUrl: './product-card.html',
})
export class ProductCard {
  product = input.required<Product>();
}
