import { createFeatureSelector, createSelector } from '@ngrx/store';

import { CounterStateModel } from '../Global/AppState.model';

export const getCounterState =
  createFeatureSelector<CounterStateModel>('counter');

export const getchannel = createSelector(
  getCounterState,
  state => state.channel
);

export const getCounter = createSelector(
  getCounterState,
  state => state.counter
);
