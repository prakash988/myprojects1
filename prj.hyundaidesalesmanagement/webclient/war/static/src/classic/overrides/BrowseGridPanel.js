/**
1 * BrowseGridPanel
 *
 * @author vladislav.kostka
 * @since 24.01.2019
 */
Ext.define('HDSM.overrides.BrowseGridPanel', {
	override: 'BC.component.grid.BrowseGridPanel',

	initComponent: function (grid) {
		this.callParent(arguments);
		const dockedItems = this.getDockedItems('toolbar[dock="top"]');
		const ui = this.getDockedItemsUI();
		this.addCls(this.getGridUI());
		dockedItems.forEach(function (item) {
			item.addCls(ui);
		})
	},

	getDockedItemsUI: function () {
		return 'browse-grid-header';
	},

	getGridUI: function () {
		return 'browse-grid';
	}
});