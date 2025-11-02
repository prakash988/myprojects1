/**
 * CellEditingPlugin override with support of mandant colors
 *
 * @author adam.dressler
 * @since 31.05.2018
 */
Ext.define('PSAFS.overrides.CellEditingPlugin', {
	override: 'BC.component.grid.plugin.CellEditingPlugin',

	requires: [
		'PSAFS.utils.MandantUtils'
	],

	init: function (grid) {
		// Add a custom class so we can distinguish whether our cell processing is used
		grid.addCls(PSAFS.utils.MandantUtils.getMandantUI('cell-edit-', grid.lookupViewModel().get('mandantContext')) );
		this.callParent(arguments);
	}
});