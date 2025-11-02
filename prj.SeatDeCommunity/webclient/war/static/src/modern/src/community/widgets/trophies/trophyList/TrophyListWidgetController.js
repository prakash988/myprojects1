/**
 *
 * @author adam.dressler
 * @since 13.06.2019
 */
Ext.define('SDSC.community.widgets.trophies.trophyList.TrophyListWidgetController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscTrophyListWidgetController',

	onWidgetInit: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			store = this.getStore('trophyStore'),
			viewParams = v.getViewParams() || {};

		if(store) {
			//force to call painted listeners in dataview
			store.removeAll();
		}

		if (viewParams.trophyId) {
			vm.set('trophyIdFromParamas', viewParams.trophyId);
		}

		this.loaded = false;
	},

	onRefresh: function () {
		var vm = this.getViewModel(),
			store = this.getStore('trophyStore');

		if (!store) {
			vm.notify();
			store = this.getStore('trophyStore');
		}
		if (store) {
			store.reload();
		}
	},

	onTrophyStoreLoad: function () {
		var vm = this.getViewModel();
		var view = this.getView();
		var trophyIdFromParamas = vm.get('trophyIdFromParamas');
		var dataview = view.lookupReference('trophiesList');
		var trophyBrowse = vm.getStore('trophyStore');

		if (trophyIdFromParamas) {
			var rec = trophyBrowse.getById(trophyIdFromParamas);
			if (rec) {
				var rowIndex = trophyBrowse.indexOf(rec);
				if (rowIndex) dataview.select(rowIndex);
			}
		}
	},

	onTrophyStoreResponseData: function (store, response) {
		var dataview = this.getView().lookupReference('trophiesList'),
			origPageSize = store.getPageSize(),
			recordPosition = response && response.data && response.data.recordPosition,
			newPageSize;

		this.loaded = this.loaded || false;

		if (recordPosition && Ext.isDefined(recordPosition.page) && !this.loaded) {
			this.loaded = true;

			newPageSize = recordPosition.page * origPageSize;

			store.currentPage = 1;
			store.setPageSize(newPageSize);
			store.load(function () {
				store.setPageSize(origPageSize);
				store.page = 1;
				var record = store.getById(recordPosition.recordId) || null;
				if (record) {
					var gridRow = dataview.getAt(dataview.mapToViewIndex(record));
					if (gridRow) {
						document.getElementById(gridRow.id).scrollIntoView();
						dataview.select(record)
					}
				}
			});
		}
	}
});