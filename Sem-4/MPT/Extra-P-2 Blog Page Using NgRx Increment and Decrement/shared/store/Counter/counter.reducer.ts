import { createReducer, on } from '@ngrx/store';

import {
  customIncrement,
  resetCounter
} from './counter.action';

import { CounterStateModel } from '../Global/AppState.model';

export const initialState: CounterStateModel = {
  counter: 0,
  channel: 'NGRX Tutorial'
};

export const counterReducer = createReducer(
  initialState,

  on(customIncrement, (state, action) => ({
    ...state,
    counter: action.action === 'add'
      ? state.counter + action.value
      : state.counter - action.value
  })),

  on(resetCounter, state => ({
    ...state,
    counter: 0
  }))
);
