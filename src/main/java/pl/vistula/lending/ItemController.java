package pl.vistula.lending;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/items")
public class ItemController {
    private final ItemRepository items;

    public ItemController(ItemRepository items) {
        this.items = items;
    }

    public record Loan(@NotBlank @Size(max = 100) String borrower) {}

    @GetMapping
    public List<Item> all() {
        return items.findAll();
    }

    @GetMapping("/{id}")
    public Item one(@PathVariable Long id) {
        return items.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Item not found"));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Item create(@Valid @RequestBody Item input) {
        Item item = new Item(); // ignore any id or borrower sent by the client
        item.setName(input.getName());
        item.setCategory(input.getCategory());
        return items.save(item);
    }

    @PutMapping("/{id}")
    public Item update(@PathVariable Long id, @Valid @RequestBody Item input) {
        Item item = one(id);
        item.setName(input.getName());
        item.setCategory(input.getCategory());
        return items.save(item);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        items.delete(one(id));
    }

    @PostMapping("/{id}/borrow")
    public Item borrow(@PathVariable Long id, @Valid @RequestBody Loan loan) {
        Item item = one(id);
        if (item.getBorrower() != null) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Item is already borrowed");
        }
        item.setBorrower(loan.borrower());
        return items.save(item);
    }

    @PostMapping("/{id}/return")
    public Item giveBack(@PathVariable Long id) {
        Item item = one(id);
        item.setBorrower(null);
        return items.save(item);
    }
}
