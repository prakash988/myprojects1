/**
 *
 * @author adam.dressler
 * @since 21.09.2018
 */
Ext.define('PSAFS.overrides.HeaderContainer', {
	override: 'Ext.grid.header.Container',

	requires: [
		'PSAFS.utils.MandantUtils'
	],

	initComponent: function () {
		this.callParent(arguments);
		this.getMenu().addBodyCls(this.getMenuCls());
	},

	getMenuCls: function () {
		var mandantContext = this.lookupViewModel() ? this.lookupViewModel().get('mandantContext') : BC.userContext;
		mandantContext = mandantContext || BC.userContext;

		return PSAFS.utils.MandantUtils.getMandantUI('browse-grid-menu-', mandantContext);
	},

	beforeMenuShow: function (menu) {
		this.callParent(arguments);
		var columnsButton = menu.items.items && menu.items.items[3];
		if (columnsButton.menu) {
			columnsButton.menu.addBodyCls(this.getMenuCls())
		}
	}
});