import { createAction, props } from '@ngrx/store';

export const customIncrement = createAction(
  '[Counter] Custom Increment',
  props<{ value: number; action: string }>()
);

export const resetCounter = createAction(
  '[Counter] Reset'
);
