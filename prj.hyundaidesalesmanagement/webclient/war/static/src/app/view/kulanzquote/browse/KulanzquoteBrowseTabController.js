/**
 * Kulanzquote browse tab controller
 */
Ext.define('HDSM.view.kulanzquote.browse.KulanzquoteBrowseTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.hdsmKulanzquoteBrowseTabController',

	requires: [
		'HDSM.i18n'
	],

	init: function () {
		const me = this,
			vm = this.getViewModel(),
			grid = this.getView().lookupReference('kulanzquoteGrid'),
			menuItems = ['-',
				{
					xtype: 'bcPrimitiveValueCombobox',
					labelStyle: 'vertical-align: middle;',
					fieldLabel: HDSM.i18n.text.JAHR,
					labelWidth: 100,
					bind: {
						store: '{jahrComboStore}',
						value: '{selectedYear}'
					},
				}];

		this.addToGridToolbar(grid, menuItems);

		vm.bind('{selectedYear}', function (selectedYear) {
			// skip first set
			if (grid.store.loadCount) {
				me.onRefresh();
			}
		}, me);
	},

	/**
	 * @param {BC.component.grid.GridPanel} grid
	 * @param {Array} menuItems
	 */
	addToGridToolbar: function(grid, menuItems) {
		const tt = grid.getDockedItems('toolbar[dock="top"]');

		if (tt.length > 0) {
			// Insert last before the `fill`...
			// In case there is no `fill` the index is `-1`. This means the insert method will insert the items last.
			var i = tt[0].items.findIndexBy(function (item) {
				return item.isFill;
			});
			tt[0].insert(i, menuItems);
		}
		else {
			var toolbar = grid.addDocked({
				xtype: 'toolbar',
				dock: 'top',
				items: menuItems
			});
			toolbar.insert(0, menuItems);
		}
	},

	onOpenDetail: function () {
		const me = this;
		const currentRecord = me.getViewModel().get('currentRecord');
		HDSM.view.main.MainTabPanel.openTab(Ext.apply({
			viewModel: {
				data: {
					idHaendler: currentRecord.getId()
				}
			}
		}, me.getView().getDetailTabConfig()));
	},

	onRefresh: function () {
		const store = this.getViewModel().getStore('gridStore');
		if (store) {
			store.reload();
		}
	}
});