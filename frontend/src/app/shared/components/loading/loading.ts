import { Component } from '@angular/core';

@Component({
  selector: 'app-loading',
  template: `
    <div class="flex justify-center h-[calc(45vh)] items-center">
      <div class="flex flex-col items-center gap-4">
        <span class="loading loading-ring loading-xl"></span>
        <span class="text-md font-semibold text-secondary">Puede tardar un momento</span>
      </div>
    </div>
  `,
})
export class Loading {}
