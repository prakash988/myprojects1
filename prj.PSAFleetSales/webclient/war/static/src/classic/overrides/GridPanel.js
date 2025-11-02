/**
 * GridPanel override with support of mandant spscific css class
 *
 * @author adam.dressler
 * @since 19.06.2018
 */
Ext.define('PSAFS.overrides.GridPanel', {
	override: 'BC.component.grid.GridPanel',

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

	getGridMandantUI: function () {
		var mandantContext = this.lookupViewModel() ? this.lookupViewModel().get('mandantContext') : BC.userContext;
		mandantContext = mandantContext || BC.userContext;

		return PSAFS.utils.MandantUtils.getMandantUI('grid-panel-', mandantContext);
	},

	getDockedItemsMandantUI: function () {
		var mandantContext = this.lookupViewModel() ? this.lookupViewModel().get('mandantContext') : BC.userContext;
		mandantContext = mandantContext || BC.userContext;

		return PSAFS.utils.MandantUtils.getMandantUI('grid-header-', mandantContext);
	}
});