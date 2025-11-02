/**
 * GridExportPlugin override with mandantContext parameter
 *
 * @author adam.dressler
 * @since 05.02.2018
 */
Ext.define('PSAFS.overrides.GridExportPlugin', {
	override: 'BC.component.grid.plugin.GridExportPlugin',

	requires: [
		'PSAFS.utils.MandantUtils'
	],

	init: function () {
		this.callParent(arguments);
		var me = this,
			grid = this.getCmp(),
			exportButton = this.__exportButton,
			requestConfig = {context: { mandantContext: grid.lookupViewModel().get('mandantContext') }};

		requestConfig = Ext.Object.merge(this.getRequestConfig(), requestConfig);

		this.setRequestConfig(requestConfig);


		exportButton.setUI(exportButton.getMandantUI());

		var exportMenu = exportButton.getMenu && exportButton.getMenu();

		exportMenu.items.items.forEach(function (button) {
			button.addCls(me.getMenuUI());
		});

		exportMenu.addCls(this.getMenuUI());
	},

	getMenuUI: function () {
		var grid = this.getCmp();
		var mandantContext = grid.lookupViewModel() ? grid.lookupViewModel().get('mandantContext') : BC.userContext;
		mandantContext = mandantContext || BC.userContext;

		return PSAFS.utils.MandantUtils.getMandantUI('export-menu-button-', mandantContext);
	}
});