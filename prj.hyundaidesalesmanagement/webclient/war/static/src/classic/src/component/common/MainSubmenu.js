/**
 * Submenu used in main menu buttons
 *
 * @author adam.dressler
 * @since 24.11.2017
 */
Ext.define('HDSM.component.common.MainSubmenu', {
	extend: 'Ext.menu.Menu',
	alias: 'widget.hdsmMainSubmenu',

	cls: 'main-menu-item main-submenu',
	buttonAlign: 'left',

	listeners: {
		render: function (menu) {
			const firstButton = menu.items.items[0];

			if (firstButton) {
				firstButton.setStyle('padding-top', '8px');
			}
		}
	}

});