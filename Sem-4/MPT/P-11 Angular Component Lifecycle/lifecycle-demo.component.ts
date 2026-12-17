import {
  Component,
  ChangeDetectorRef,
  OnInit,
  OnChanges,
  DoCheck,
  AfterViewInit,
  OnDestroy
} from '@angular/core';

import { LifecycleChildComponent } from
  '../lifecycle-child/lifecycle-child.component';

import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-lifecycle-demo',
  standalone: true,
  imports: [LifecycleChildComponent, CommonModule],
  templateUrl: './lifecycle-demo.component.html',
  styleUrls: ['./lifecycle-demo.component.css']
})
export class LifecycleDemoComponent implements
  OnInit,
  OnChanges,
  DoCheck,
  AfterViewInit,
  OnDestroy {

  parentProp = 'Initial Parent Value';
  childText = 'Child Component';
  message = '';
  showChild: boolean = true;

  constructor(private cdr: ChangeDetectorRef) {}

  ngOnInit(): void {
    this.log('ngOnInit');
  }

  ngOnChanges(): void {
    this.log('ngOnChanges');
  }

  ngDoCheck(): void {
    this.log('ngDoCheck');
  }

  ngAfterViewInit(): void {
    this.log('ngAfterViewInit');
  }

  ngOnDestroy(): void {
    this.log('ngOnDestroy');
  }

  toggleChild(): void {
    this.showChild = !this.showChild;
  }

  onChildEvent(event: string): void {
    console.log('event =========== ', event);

    this.message += event + '<br>';

    this.cdr.detectChanges();
  }

  private log(hook: string): void {
    console.log(`LifecycleDemoComponent ${hook}`);
  }
}
