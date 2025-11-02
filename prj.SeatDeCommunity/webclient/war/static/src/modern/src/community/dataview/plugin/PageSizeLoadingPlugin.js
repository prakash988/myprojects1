/**
 * TODO - add description
 *
 * @author adam.dressler
 * @since 13.08.2019
 */
Ext.define('SDSC.community.dataview.plugin.PageSizeLoadingPlugin', {
	extend: 'Ext.plugin.Abstract',
	alias: 'plugin.sdscPageSizeLoadingPlugin',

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
				var cmp = this.up(),
					store = this.up().getStore();

				cmp.currentPluginPage = cmp.currentPluginPage || 2;
				store.originalPageSize = store.originalPageSize || JSON.parse(JSON.stringify(store.getPageSize()));
				store.lastPageSize = JSON.parse(JSON.stringify(store.getPageSize()));
				store.setPageSize(store.originalPageSize * cmp.currentPluginPage);

				store.loadPage(1, {
					scope: this,
					callback: function () {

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

		var mainBodyBar = cmp.up('sdscMainBodyBar');

		if (mainBodyBar) {
			mainBodyBar.on('activeItemchange', function () {
				var store = cmp.getStore(),
					originalPageSize = store ? store.originalPageSize : null;

				if (store && originalPageSize) {
					store.setPageSize(originalPageSize);
				}
			})
		}

		// disable grid scrolling, we only want to scroll through main right scrollbar
		if (cmp.getScrollable()) {
			cmp.getScrollable().onWheel = Ext.emptyFn;
		}

		var loadMoreBtn = cmp.add(this.getLoadMoreBtn()),
			fixHeight = function (cmp) {
				cmp.suspendEvent('heightchange');
				var rows = cmp.query('gridrow'),
					itemsInStore = cmp.getStore().count(),
					rowHeight, headerHeight;

				cmp.setHeight(55);

				// fix loadMoreBtn position
				loadMoreBtn.addCls('no-transform');

				if (cmp.getHeaderContainer) {
					headerHeight = cmp.getHeaderContainer().el.dom.getBoundingClientRect().height;
				}

				if (rows.length || itemsInStore) {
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
				 cmp.setMinHeight(height);

				cmp.resumeEvent('heightchange')
			};

		cmp.on('refresh', fixHeight);
		cmp.on('storechange', function (grid, store) {
			if (Ext.isEmpty(store)){
				return;
			}
			store.originalPageSize = store.originalPageSize || JSON.parse(JSON.stringify(store.getPageSize()));

			var lastSorter,
				lastDirection,
				lastStoreExtraParams = {};

			store.updatePageSize = function () {
				var storeTotalItemCount = store.count(),
					itemsToLoad = store.totalCount - storeTotalItemCount,
					count = itemsToLoad < store.originalPageSize ? itemsToLoad : store.originalPageSize;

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
						lastSorter = operationSorters;
						lastDirection = operationSorters && operationSorters.getDirection();

						store.setPageSize(store.originalPageSize);
						store.page = 1;
						operation.setPage(1);
						store.currentPage = 1;
						operation.setStart(0);
						store.setData([]);
						operation.setLimit(store.originalPageSize);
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
						count = itemsToLoad < store.originalPageSize ? itemsToLoad : store.originalPageSize;

					fixHeight(grid);
					grid.setEmptyText('');

					store.lastLoadedrecord = store.lastLoadedrecord || {};

					if (!Ext.Object.isEmpty(store.lastLoadedrecord)) {
						store.lastLoadedrecordFromNewData = store.getById(store.lastLoadedrecord.getId());

						if (store.lastLoadedrecordFromNewData) {
							var row = cmp.getAt(store.indexOf(store.lastLoadedrecordFromNewData)),
								rowId = row && row.el.dom.id;

							if (row && rowId) {
								document.getElementById(rowId).scrollIntoView();
							}
						}
					}

					store.lastLoadedrecord = store.getAt(store.count() - 1);

					if (data) {
						grid.currentPluginPage = Math.ceil(storeTotalItemCount / store.originalPageSize) + 1;
					}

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