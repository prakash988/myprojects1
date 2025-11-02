/**
 * TODO - add description
 *
 * @author Sreeraj Rajappan
 * @since 14-11-2018
 */
Ext.define('SDSC.view.component.main.MainMenuButton', {
    extend: 'Ext.Button',
	alias: 'widget.sdscMainMenuButton',

	cls: 'main-menu-button',

	bind: {
		textAlign: '{mainMenuButtonTextAlign}',
		hidden: '{buttonsHidden}'
	}
});