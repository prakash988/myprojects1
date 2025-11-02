/**
 * Main SubMenu
 *
 * @author vivek.gn
 * @since 7/30/2019
 */
Ext.define('SDBP.component.main.MainSubMenu', {
	extend: 'Ext.menu.Menu',
	alias: 'widget.sdbpMainSubMenu',

	ui: 'mainSubMenu',

	plain: true,
	showSeparator: false,

	defaults: {
		textAlign: 'left',
		ui: 'main-sub-menu-button'
	}
});