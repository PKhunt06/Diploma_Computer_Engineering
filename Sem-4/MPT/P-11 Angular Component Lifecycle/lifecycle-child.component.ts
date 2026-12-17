import {
  Component,
  OnInit,
  Input,
  Output,
  EventEmitter,
  OnChanges,
  DoCheck,
  AfterViewInit,
  OnDestroy
} from '@angular/core';

@Component({
  selector: 'app-lifecycle-child',
  standalone: true,
  imports: [],
  templateUrl: './lifecycle-child.component.html',
  styleUrls: ['./lifecycle-child.component.css']
})
export class LifecycleChildComponent implements
  OnInit,
  OnChanges,
  DoCheck,
  AfterViewInit,
  OnDestroy {

  @Input() childProp: string | undefined;
  @Output() childEvent = new EventEmitter<string>();

  showNgDoCheck = false;

  constructor() {}

  ngOnInit(): void {
    this.log('ngOnInit');
    this.childEvent.emit('Child Component ngOnInit Triggered');
  }

  ngOnChanges(): void {
    this.log('ngOnChanges');
    this.childEvent.emit('Child Component ngOnChanges Triggered');
  }

  ngDoCheck(): void {
    this.log('ngDoCheck');
  }

  ngAfterViewInit(): void {
    this.log('ngAfterViewInit');
    this.childEvent.emit('Child Component ngAfterViewInit Triggered');
  }

  ngOnDestroy(): void {
    this.log('ngOnDestroy');
    this.childEvent.emit('Child Component ngOnDestroy Triggered');
  }

  triggerEvent(): void {
    this.childEvent.emit('Child Event Triggered');
  }

  private log(hook: string): void {
    console.log(`LifecycleChildComponent ${hook}`);
  }
}
