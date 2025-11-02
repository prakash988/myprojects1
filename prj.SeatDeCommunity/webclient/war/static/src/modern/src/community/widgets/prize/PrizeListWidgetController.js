/**
 * PrizeList Widget Controller
 *
 * @author priyanka.khatawate
 * @since 27-05-2019
 */

Ext.define('SDSC.community.widgets.prize.PrizeListWidgetController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscPrizeListWidgetController',

	requires: [
		'BC.modelGen.KeyValueOTOModel',
		'BC.utils.RecordUtils',
		'BC.utils.RequestUtils',
		'BC.utils.ResourceUtils',
		'Ext.menu.Menu',
		'SDSC.i18n'
	],

	uses: [
		'BC.utils.TaskUtils'
	],


	onRefresh: function () {

		var vm = this.getViewModel(),
			store = this.getStore('prizeListStore');

		if (!store) {
			vm.notify();
			store = this.getStore('prizeListStore');
		}
		if (store) {
			store.reload();
		}
	},
	onPrizeListResponseData: function (store, result) {
		var vm = this.getViewModel();
		/**
		 * @type {	SDSC.prize.PrizeBrowseViewOTO} data
		 */

		var data = result.data;
		if (result.success && data) {
			vm.set('prizeListExportPermissionLevel', data.prizeListExportPermissionLevel);
			vm.set('prizeImportPermissionLevel', data.prizeImportPermissionLevel);
			vm.set('prizeModificationPermissionLevel', data.prizeModificationPermissionLevel);
		}
	},

	onExecuteFilter: function () {
		var vm = this.getViewModel(),
			year = vm.get('year'),
			active = vm.get('active'),
			salesmanSelection = vm.get('salesmanSelection');


		vm.set('filterYear', year);
		vm.set('filterActive', active);
		vm.set('filterSalesmanId', BC.utils.RecordUtils.idOf(salesmanSelection));

		vm.notify();
		this.onRefresh();
	},

	onResetFilter: function () {
		var vm = this.getViewModel();

		vm.set('year', null);
		vm.set('active', null);
		vm.set('salesmanSelection', null);

		vm.set('filterYear', null);
		vm.set('filterActive', null);
		vm.set('filterSalesmanId', null);

		vm.notify();
		this.onRefresh();
	},

	onActiveFilterChange: function (cmp, newValue) {
		var vm = this.getViewModel();
		//vm.set('active', newValue);
		vm.notify();
		this.onRefresh();
	},

	onEdit: function (grid, info) {
		var me = this,
			prizeId = info.record.get('prizeId'),
			dialog = me.getView().getPrizeModificationDialog();
		dialog.prizeId = prizeId;
		dialog.show();
	},

	onGridCellMenuTap: function (grid, info) {
		if (info.column.getDataIndex() === 'documentAttached' && info.record.data.documentAttached) {
			var vm = this.getViewModel(),
				record = info.record,
				prizeId = record.getId();

			BC.utils.RequestUtils
				.ajax({
					url: 'prize/readAvailablePrizeDocumentList.json',
					tContext: vm.get('tContext'),
					params: {
						prizeId: prizeId
					}
				})
				.then(function (result) {
					var data = result.data;
					var menuItems = [];
					for (var i = 0; i < data.length; i++) {
						menuItems.push({
							text: data[i].text,
							docId: data[i].id,
							handler: function () {
								docDownload(this)
							}
						})
					}
					var currLoc = info.tool.element.getXY();
					var menu = Ext.create('Ext.menu.Menu', {
						items: menuItems,
						listeners: {
							hide: function (menu) {
								menu.destroy()
							}
						}
					});
					var docDownload = function (e) {
						BC.utils.ResourceUtils.downloadDocument(
							{ url: 'system/readDocument.downmedia' },
							{ docId: e.docId }
						)
					};
					menu.showAt.apply(menu, currLoc);
					info.event.stopEvent();
					return false;
				})
		} else {
			return false
		}
	},
	/**
	 *
	 * @param dialog
	 * @param {SDSC.common.RecordPositionInResultSetOTO} position
	 */
	onPrizeModificationCreated: function (position) {
		if (!position.isRecordFound) {
			this.getViewModel().getStore('prizeListStore').reload();
			return;
		}
		var grid = this.getView().down('grid'),
			vm = this.getViewModel(),
			store = this.getStore('prizeListStore'),
			origPageSize = store.getPageSize();
		store.currentPage = 1;
		store.setPageSize(position.page * origPageSize);
		store.load(function (records, operation, success) {
			store.setPageSize(origPageSize);
			store.currentPage = position.page;
			var record = store.getById(position.recordId) || null;
			vm.set('selectedRecord', record);
			if (record) {
				// grid.scrollToRecord(record);   //it doesn't work here - grid doesn't have own scrollbar
				var gridRow = grid.getAt(grid.mapToViewIndex(record));
				document.getElementById(gridRow.id).scrollIntoView();
			}
		});
	},

	onPrizeImport: function () {
		var me = this,
			v = me.getView(),
			dlg = v.getPrizeImportDialog(),
			vm = dlg.getViewModel(),
			document = vm.get('document');

		dlg.destroy();

		BC.utils.TaskUtils.runAsyncTaskProcess({
			requestConfig: {
				url: 'prize/importPrizes.json',
				params: {
					documentId: document ? document.id : null
				}
			},
			processTitle: SDSC.i18n.text.GEWINNE_IMPORT_LAUFT_,
			statusInterval: 3000,
			isModern: true,
			refreshType: 'wait',
			finishCallbackFn: function (result, success) {
				if (success) {
					me.onRefresh();
				}
			}
		});
	}

});
