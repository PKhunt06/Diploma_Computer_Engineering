import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { RouterOutlet } from '@angular/router';
import { HighlightDirective } from './highlight.directive';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [
    RouterOutlet,
    FormsModule,
    CommonModule,
    HighlightDirective
  ],
  templateUrl: './app.component.html',
  styleUrl: './app.component.css'
})
export class AppComponent {

  movieTitle = 'Movie List';

  movies: Movie[] = [
    {
      title: 'Zee',
      director: 'Byron Rich',
      cast: 'Idris Bateman',
      releaseDate: 'March 4, 2016'
    },
    {
      title: 'Captain America',
      director: 'Anthony Joe',
      cast: 'Scarlett Johansson',
      releaseDate: 'May 6, 2016'
    },
    {
      title: 'X-Men',
      director: 'Bryan',
      cast: 'Jennifer Munn',
      releaseDate: 'May 27, 2016'
    }
  ];
}

class Movie {
  title: string | undefined;
  director: string | undefined;
  cast: string | undefined;
  releaseDate: string | undefined;
}
