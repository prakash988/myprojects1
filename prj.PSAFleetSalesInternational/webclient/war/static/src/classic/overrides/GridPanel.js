/**
 * GridPanel override with support of mandant spscific css class
 *
 * @author adam.dressler
 * @since 19.06.2018
 */
Ext.define('PSAFS.overrides.GridPanel', {
	override: 'BC.component.grid.GridPanel',

	initComponent: function (grid) {
		this.callParent(arguments);
		var dockedItems = this.getDockedItems('toolbar[dock="top"]');

		this.addCls('grid-panel-psa');

		dockedItems.forEach(function (item) {
			item.addCls('grid-header-psa')
		})
	}
});