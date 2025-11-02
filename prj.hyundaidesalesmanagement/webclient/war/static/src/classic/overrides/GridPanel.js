/**
 * GridPanel override with support of css class
 *
 * @author vladislav.kostka
 * @since 30.01.2019
 */
Ext.define('HDSM.overrides.GridPanel', {
	override: 'BC.component.grid.GridPanel',

	initComponent: function (grid) {
		this.callParent(arguments);
		const dockedItems = this.getDockedItems('toolbar[dock="top"]');
		this.addCls('grid-panel');
		dockedItems.forEach(function (item) {
			item.addCls('grid-header')
		})
	}
});