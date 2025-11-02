/**
 *
 * @author adam.dressler
 * @since 28.02.2019
 */
Ext.define('SDSC.community.dataview.plugin.InfiniteLoading', {
	extend: 'Ext.plugin.Abstract',
	alias: 'plugin.sdscInfiniteLoading',

	requires: [
		'SDSC.i18n'
	],

	config: {
		loadMoreBtn: {
			xtype: 'button',
			text: 'LoadMore',
			ui: 'white',
			cls: 'load-more-button no-transform',
			hidden: true,
			handler: function () {
				var me = this,
					store = this.up().getStore();

				store.nextPage({
					addRecords: true,
					callback: function () {
						document.getElementById(me.el.dom.id).scrollIntoView(false);
					}
				});
			}
		},
		ignoreStoreExtraParams: false
	},

	init: function (cmp) {
		var me = this;
		this.callParent(arguments);
		cmp.setScrollable(false);

		// disable grid scrolling, we only want to scroll through main right scrollbar
		if (cmp.getScrollable()) {
			cmp.getScrollable().onWheel = Ext.emptyFn;
		}

		var loadMoreBtn = cmp.add(this.getLoadMoreBtn()),
			fixHeight = function (cmp) {
				cmp.suspendEvent('heightchange');
				var rows = cmp.query('gridrow'),
					itemsInStore = cmp.getStore().count(),
					rowHeight;
				cmp.setHeight(55);

				// fix loadMoreBtn position
				loadMoreBtn.addCls('no-transform');

				var headerHeight = cmp.getHeaderContainer().el.dom.getBoundingClientRect().height;

				if (rows.length) {
					rows.forEach(function (row) {
						rowHeight = row.el.dom.getBoundingClientRect().height;
						cmp.setHeight(cmp.getHeight() + rowHeight);
					});

					if (itemsInStore > rows.length) {
						var missingRows = itemsInStore - rows.length;

						for (var i = 0; i < missingRows; i++) {
							cmp.setHeight(cmp.getHeight() + rowHeight);
						}
					}

					// fix loadMoreBtn position
					loadMoreBtn.removeCls('no-transform');
				}

				var loadMoreBtnHeigh = loadMoreBtn.getHeight() || loadMoreBtn.el.dom.getBoundingClientRect().height,
					height = cmp.getHeight() + headerHeight + loadMoreBtnHeigh;

				cmp.setHeight(height);

				cmp.resumeEvent('heightchange')
			};

		cmp.on('refresh', fixHeight);
		cmp.on('storechange', function (grid, store) {
			var lastSorter,
				lastDirection,
				lastStoreExtraParams = {};

			store.updatePageSize = function (newVal) {
				var storeTotalItemCount = store.count(),
					itemsToLoad = store.totalCount - storeTotalItemCount,
					count = itemsToLoad < newVal ? itemsToLoad : newVal;

				if (storeTotalItemCount < store.getTotalCount()) {
					loadMoreBtn.setDisabled(false);
					loadMoreBtn.setText(count + ' ' + SDSC.i18n.text.community.plugin.ListPaging.LOAD_MORE_TEXT)
				} else {
					loadMoreBtn.setDisabled(true);
					loadMoreBtn.setText(SDSC.i18n.text.community.plugin.ListPaging.NO_MORE_RECORDS)
				}
			};

			fixHeight(grid);
			if (store) {
				store.on('beforeLoad', function (opStore, operation) {
					var operationSorters = operation.getSorters() && operation.getSorters()[0],
						operationSorterName = operationSorters && operationSorters.getProperty(),
						lastSorterName = lastSorter && lastSorter.getProperty(),
						operationSortersDirection = operationSorters && operationSorters.getDirection(),
						storeExtraParams = opStore.getProxy().getExtraParams();

					var resetLoading = function () {
						operation.setPage(1);
						operation.setStart(0);
						store.setData([]);
						store.page = 1;
						store.currentPage = 1;

						lastSorter = operationSorters;
						lastDirection = operationSorters && operationSorters.getDirection();
					};

					if (lastSorterName !== operationSorterName) {
						resetLoading();
					}

					if (operationSortersDirection !== lastDirection) {
						resetLoading();
					}

					if (Object.keys(lastStoreExtraParams).length) {
						if (Object.keys(lastStoreExtraParams).length === Object.keys(storeExtraParams).length) {
							if (!Ext.Object.equals(lastStoreExtraParams, storeExtraParams) && !me.getIgnoreStoreExtraParams()) {
								resetLoading();
							}
						} else {
							resetLoading();
						}
					}

					lastStoreExtraParams = storeExtraParams;
				});

				store.on('load', function (store, data) {
					var storeTotalItemCount = store.count(),
						itemsToLoad = store.totalCount - storeTotalItemCount,
						count = itemsToLoad < store.pageSize ? itemsToLoad : store.pageSize;

					fixHeight(grid);
					grid.setEmptyText('');

					if (data) {
						loadMoreBtn.setHidden(false);
						if (storeTotalItemCount < store.getTotalCount() && data.length) {
							loadMoreBtn.setDisabled(false);
							loadMoreBtn.setText(count + ' ' + SDSC.i18n.text.community.plugin.ListPaging.LOAD_MORE_TEXT)
						} else {
							loadMoreBtn.setDisabled(true);
							loadMoreBtn.setText(SDSC.i18n.text.community.plugin.ListPaging.NO_MORE_RECORDS)
						}
					}
				});
			}
		});
	}
});
