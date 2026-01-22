package hubby;

import io.dropwizard.core.Application;
import io.dropwizard.core.setup.Bootstrap;
import io.dropwizard.core.setup.Environment;

public class hubby.botApplication extends Application<hubby.botConfiguration> {

    public static void main(final String[] args) throws Exception {
        new hubby.botApplication().run(args);
    }

    @Override
    public String getName() {
        return "hubby.bot";
    }

    @Override
    public void initialize(final Bootstrap<hubby.botConfiguration> bootstrap) {
        // TODO: application initialization
    }

    @Override
    public void run(final hubby.botConfiguration configuration,
                    final Environment environment) {
        // TODO: implement application
    }

}
