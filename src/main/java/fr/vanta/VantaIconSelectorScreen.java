
package fr.vanta;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.registries.BuiltInRegistries;

import java.util.ArrayList;
import java.util.List;

public class VantaIconSelectorScreen extends Screen {

    private final Screen parent;
    private final int waypointIndex;
    private final int page;
    private final String initialSearch;

    private EditBox searchField;

    private final List<Item> displayedItems = new ArrayList<>();

    private static final int ITEMS_PER_PAGE = 20;
    private static final int COLUMNS = 5;

    public VantaIconSelectorScreen(Screen parent, int waypointIndex) {
        this(parent, waypointIndex, 0, "");
    }

    public VantaIconSelectorScreen(
            Screen parent,
            int waypointIndex,
            int page,
            String search
    ) {
        super(Component.literal("VANTA - Choisir une icône"));

        this.parent = parent;
        this.waypointIndex = waypointIndex;
        this.page = page;
        this.initialSearch = search;
    }

    @Override
    protected void init() {
        super.init();

        searchField = new EditBox(
                this.font,
                this.width / 2 - 100,
                30,
                200,
                20,
                Component.literal("Rechercher")
        );

        searchField.setHint(
                Component.literal("Ex: diamond, stone...")
        );

        searchField.setValue(initialSearch);

        this.addRenderableWidget(searchField);

        this.addRenderableWidget(
                Button.builder(
                                Component.literal("Rechercher"),
                                button -> openPage(0, searchField.getValue())
                        )
                        .bounds(this.width / 2 + 105, 30, 85, 20)
                        .build()
        );

        this.addRenderableWidget(
                Button.builder(
                                Component.literal("Aucune icône"),
                                button -> selectIcon("")
                        )
                        .bounds(this.width / 2 - 100, 60, 200, 20)
                        .build()
        );

        loadItems();

        int startX = this.width / 2 - 90;
        int startY = 110;

        for (int i = 0; i < displayedItems.size(); i++) {

            Item item = displayedItems.get(i);

            int column = i % COLUMNS;
            int row = i / COLUMNS;

            int x = startX + column * 36;
            int y = startY + row * 38;

            String id = BuiltInRegistries.ITEM
                    .getKey(item)
                    .toString();

            this.addRenderableWidget(
                    Button.builder(
                                    Component.literal(""),
                                    button -> selectIcon(id)
                            )
                            .bounds(x, y, 34, 34)
                            .build()
            );
        }

        this.addRenderableWidget(
                Button.builder(
                                Component.literal("Précédent"),
                                button -> {
                                    if (page > 0) {
                                        openPage(page - 1, initialSearch);
                                    }
                                }
                        )
                        .bounds(this.width / 2 - 100, this.height - 45, 95, 20)
                        .build()
        );

        this.addRenderableWidget(
                Button.builder(
                                Component.literal("Suivant"),
                                button -> {
                                    if ((page + 1) * ITEMS_PER_PAGE < countItems()) {
                                        openPage(page + 1, initialSearch);
                                    }
                                }
                        )
                        .bounds(this.width / 2 + 5, this.height - 45, 95, 20)
                        .build()
        );
    }

    private void loadItems() {

        displayedItems.clear();

        String search = initialSearch.toLowerCase();

        int start = page * ITEMS_PER_PAGE;
        int end = start + ITEMS_PER_PAGE;

        int currentIndex = 0;

        for (Item item : BuiltInRegistries.ITEM) {

            String id = BuiltInRegistries.ITEM
                    .getKey(item)
                    .toString()
                    .toLowerCase();

            if (!search.isEmpty() && !id.contains(search)) {
                continue;
            }

            if (currentIndex >= start && currentIndex < end) {
                displayedItems.add(item);
            }

            currentIndex++;

            if (currentIndex >= end) {
                break;
            }
        }
    }

    private int countItems() {

        int count = 0;
        String search = initialSearch.toLowerCase();

        for (Item item : BuiltInRegistries.ITEM) {

            String id = BuiltInRegistries.ITEM
                    .getKey(item)
                    .toString()
                    .toLowerCase();

            if (search.isEmpty() || id.contains(search)) {
                count++;
            }
        }

        return count;
    }

    private void openPage(int newPage, String search) {

        Minecraft.getInstance().setScreenAndShow(
                new VantaIconSelectorScreen(
                        parent,
                        waypointIndex,
                        newPage,
                        search
                )
        );
    }

    private void selectIcon(String icon) {

        if (waypointIndex >= 0
                && waypointIndex < VantaWaypointManager.WAYPOINTS.size()) {

            VantaWaypointManager.WAYPOINTS
                    .get(waypointIndex)
                    .setIcon(icon);

            VantaWaypointManager.saveCurrentWorld();
        }

        Minecraft.getInstance().setScreenAndShow(parent);
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics) {

        super.extractRenderState(graphics);

        graphics.centeredText(
                this.font,
                Component.literal("CHOISIS UN OBJET OU UN BLOC"),
                this.width / 2,
                10,
                0xFFFFFFFF
        );

        int startX = this.width / 2 - 90;
        int startY = 110;

        for (int i = 0; i < displayedItems.size(); i++) {

            Item item = displayedItems.get(i);

            int column = i % COLUMNS;
            int row = i / COLUMNS;

            int x = startX + column * 36 + 9;
            int y = startY + row * 38 + 9;

            graphics.item(
                    new ItemStack(item),
                    x,
                    y
            );
        }
    }
}
