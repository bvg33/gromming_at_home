package com.grooming.telegram.bot.commands;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Component
public class CommandsProvider
{
    @Autowired
    private ApplicationContext context;

    public ICommand getSuitableCommand(CommandTypes type)
    {
        Collection<ICommand> commands = getAllCommands();
        return commands.stream().filter(command -> command.getCommandType().equals(type))
                .findFirst()
                .orElseThrow();
    }

    private List<ICommand> getAllCommands()
    {
        return new ArrayList<>(context.getBeansOfType(ICommand.class).values());
    }
}
