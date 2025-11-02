/**
 * MainSubMenuButton
 *
 * @author adam.dressler
 * @since 24.11.2017
 */

Ext.define('HDSM.component.common.MainSubMenuButton', {
	extend: 'Ext.button.Button',
	alias: 'widget.hdsmMainSubMenuButton',


	cls: 'main-submenu-item',
	ui: 'main-submenu-item',
	textAlign: 'left',

	style: 'padding-top: 4px; padding-bottom: 4px; margin-left: 0px; padding-left: 0px;',

	listeners: {
		render: function () {
			this.onAfter('click', function () {
				this.up().hide();
			})
		}
	}
});