export interface CounterStateModel {
  counter: number;
  channel: string;
}

export interface AppStateModel {
  counter: CounterStateModel;
}
