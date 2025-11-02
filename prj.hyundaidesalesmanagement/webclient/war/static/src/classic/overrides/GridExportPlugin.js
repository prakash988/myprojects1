/**
 * GridExportPlugin override with mandantContext parameter
 *
 * @author adam.dressler
 * @since 05.02.2018
 */
Ext.define('HDSM.overrides.GridExportPlugin', {
	override: 'BC.component.grid.plugin.GridExportPlugin',

	init: function () {
		this.callParent(arguments);
		const me = this;
		const exportButton = this.__exportButton;

		exportButton.setUI(exportButton.getUI());
		// const exportMenu = exportButton.getMenu && exportButton.getMenu();
		// exportMenu.items.items.forEach(function (button) {
		// 	button.addCls(me.getUI());
		// 	button.setUI(me.getUI());
		// });
		// exportMenu.addCls(this.getUI());
		// exportMenu.setUI(this.getUI());
	},

	getUI: function () {
		return 'export-menu-button';
	}
});