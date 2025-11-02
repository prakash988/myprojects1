/**
 * Submenu used in main menu buttons
 *
 * @author adam.dressler
 * @since 24.11.2017
 */
Ext.define('PSAFS.view.common.component.MainSubmenu', {
    extend: 'Ext.menu.Menu',
	alias: 'widget.psafsMainSubmenu',

	cls: 'main-menu-item',
	buttonAlign: 'left',

	listeners: {
		render: function(menu){
			var firstButton = menu.items.items[0];

			if (firstButton){
				firstButton.setStyle('padding-top', '8px');
			}
		}
	}

});