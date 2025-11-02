/**
 * TODO - add description
 *
 * @author adam.dressler
 * @since 25.05.2018
 */
Ext.define('PSAFS.overrides.BrowseGridPanel', {
	override: 'BC.component.grid.BrowseGridPanel',

	requires: [
		'PSAFS.utils.MandantUtils'
	],

	initComponent: function (grid) {
		this.callParent(arguments);
		var dockedItems = this.getDockedItems('toolbar[dock="top"]'),
			mandantUI = this.getDockedItemsMandantUI();

		this.addCls(this.getGridMandantUI());

		dockedItems.forEach(function (item) {
			item.addCls(mandantUI)
		})
	},

	getDockedItemsMandantUI: function () {
		var mandantContext = this.lookupViewModel() ? this.lookupViewModel().get('mandantContext') : BC.userContext;
		mandantContext = mandantContext || BC.userContext;

		return PSAFS.utils.MandantUtils.getMandantUI('browse-grid-header-', mandantContext);
	},

	getGridMandantUI: function () {
		var mandantContext = this.lookupViewModel() ? this.lookupViewModel().get('mandantContext') : BC.userContext;
		mandantContext = mandantContext || BC.userContext;

		return PSAFS.utils.MandantUtils.getMandantUI('browse-grid-', mandantContext);
	}
});