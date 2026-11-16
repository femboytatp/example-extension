package meowtils.extension;

import wtf.tatp.meowtils.config.Config;
import wtf.tatp.meowtils.extension.Extension;

/**
 * This is a module class, it is registered in our Main class. In-game it will show up as a new module
 * in the Extensions category.
 */
public class ExampleModule extends Extension {

    @Config public boolean enabled = false; /// You should always keep an "enabled" boolean for each module. This represents the current module state.
    @Config public int key = 0; /// You should always keep a "key" int, this represents currently bound keycode to this module.

    public ExampleModule() {
        /// Module name & author, author should be you and name should be something relevant to your feature.
        super("ExampleModule", "You");
        // Register tooltips, sub-components, etc.
    }
}