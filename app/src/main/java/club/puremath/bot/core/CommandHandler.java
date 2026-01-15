package club.puremath.bot.core;

import java.lang.System.Logger;
import java.lang.System.Logger.Level;

import jakarta.annotation.Nonnull;

import lombok.experimental.UtilityClass;

import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.Permission;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.interactions.InteractionContextType;
import net.dv8tion.jda.api.interactions.commands.DefaultMemberPermissions;
import net.dv8tion.jda.api.interactions.commands.OptionType;
import net.dv8tion.jda.api.interactions.commands.build.Commands;
import net.dv8tion.jda.api.interactions.commands.build.OptionData;
import net.dv8tion.jda.api.requests.restaction.CommandListUpdateAction;

/**
 * Class to handle operations with slash commands.
 * This class is used to handle operations with slash commands recognised by the bot.
 */
@UtilityClass
public final class CommandHandler {
    @Nonnull
    private static final Logger LOGGER = System.getLogger(CommandHandler.class.getName());

    /**
     * Updates the list of commands to Discord and loads them on to the bot.
     * 
     * @param commands The CommandListUpdateAction of the bot.
     */
    public static void loadCommands(@Nonnull CommandListUpdateAction commands) {
        LOGGER.log(Level.INFO, "Loading bot commands.");
        System.out.println("Loading bot commands.");

        // commands.addCommands(

        // ).queue();

        LOGGER.log(System.Logger.Level.INFO, "Commands finished loading!");
        System.out.println("Commands finished loading!");
    }

    /**
     * Handles slash commands for the bot.
     * 
     * @param jda The JDA instance
     * @param event The slash command event
     */
    public static void handleSlashCommand(@Nonnull JDA jda, @Nonnull SlashCommandInteractionEvent event) {
        // if (BannedUsersManager.isBanned(event.getUser().getIdLong())) {
        //     event.reply("❌ You are globally banned from using this bot.").setEphemeral(true).queue();
        //     LOGGER.log(Level.INFO, "Banned user {0} ({1}) attempted to use command: {2}", 
        //         event.getUser().getGlobalName(), event.getUser().getId(), event.getName()
        //     );
        //     return;
        // }
        switch (event.getName()) {
            // Admin

            // Default
            default -> event.reply("Invalid command!").setEphemeral(true).queue();
        }
    }
}
