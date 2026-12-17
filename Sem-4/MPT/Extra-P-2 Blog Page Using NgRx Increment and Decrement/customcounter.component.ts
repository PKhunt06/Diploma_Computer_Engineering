import {
  Component,
  OnDestroy,
  OnInit
} from '@angular/core';

import { SharedModule } from '../../../shared/shared.module';

import { Store } from '@ngrx/store';
import { Subscription } from 'rxjs';

import {
  customIncrement,
  resetCounter
} from '../../../shared/store/Counter/counter.action';

import {
  getchannel,
  getCounter
} from '../../../shared/store/Counter/counter.selector';

import { AppStateModel } from '../../../shared/store/Global/AppState.model';

@Component({
  selector: 'app-customcounter',
  standalone: true,
  imports: [SharedModule],
  templateUrl: './customcounter.component.html',
  styleUrl: './customcounter.component.css'
})
export class CustomcounterComponent implements OnInit, OnDestroy {

  counterInput = 1;

  actionType = 'add';

  channelname = '';

  counter = 0;

  countersubscribe!: Subscription;

  constructor(private store: Store<AppStateModel>) {}

  ngOnInit(): void {

    this.countersubscribe = this.store.select(getchannel).subscribe(data => {
      this.channelname = data;
    });

    this.store.select(getCounter).subscribe(data => {
      this.counter = data;
    });
  }

  OnIncrement(): void {

    this.store.dispatch(
      customIncrement({
        value: Number(this.counterInput),
        action: this.actionType
      })
    );

  }

  OnReset(): void {
    this.store.dispatch(resetCounter());
  }

  ngOnDestroy(): void {

    if (this.countersubscribe) {
      this.countersubscribe.unsubscribe();
    }

  }
}
