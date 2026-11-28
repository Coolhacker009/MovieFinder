package ml.univ.filmfinder;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;

import java.util.ArrayList;
import java.util.List;

import ml.univ.filmfinder.adapter.MovieAdapter;
import ml.univ.filmfinder.databinding.ActivityMainBinding;
import ml.univ.filmfinder.model.FakeData;
import ml.univ.filmfinder.model.Movie;


public class MainActivity extends AppCompatActivity {
    private static final String TAG = "MovieFinder";
    private ActivityMainBinding binding;
    private MovieAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        adapter = new MovieAdapter(movie ->
                Toast.makeText(this, movie.getTitle(), Toast.LENGTH_SHORT).show());
        binding.rvMovies.setLayoutManager(
                new GridLayoutManager(this, getResources().getInteger(R.integer.span_count)));
        binding.rvMovies.setAdapter(adapter);
        adapter.setMovies(ml.univ.filmfinder.model.FakeData.movies());


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        binding.btnSearch.setOnClickListener(v -> onSearchClicked());
    }
        private void onSearchClicked() {
            String query = binding.etQuery.getText().toString().trim();
            List<Movie> result = new ArrayList<>();
            for (ml.univ.filmfinder.model.Movie m : FakeData.movies()) {
                if (m.getTitle().toLowerCase().contains(query.toLowerCase())) {
                    result.add(m);
                }
            }
            adapter.setMovies(result);
            binding.tvMessage.setText(result.isEmpty()
                    ? getString(R.string.msg_no_result)
                    : getString(R.string.msg_welcome));
        }
    }