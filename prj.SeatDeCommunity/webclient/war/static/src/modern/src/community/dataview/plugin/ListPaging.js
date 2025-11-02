/**
 * Customize the ListPaging plugin
 * - loadMoreText is calculated from its store.pageSize
 * - loadMore button style
 * - When it is used in grid and user changes the sort order then we have to load first page (user can not navigate backward)
 *    - see here: "beforesort" and "beforeload"
 *
 *
 * @author petr.darbujan
 * @since 12.02.2019
 */
Ext.define('SDSC.community.dataview.plugin.ListPaging', {
	extend: 'Ext.dataview.plugin.ListPaging',
	alias: 'plugin.sdscListPaging',

	requires: [
		'SDSC.i18n'
	],

	noMoreRecordsText: SDSC.i18n.text.community.plugin.ListPaging.NO_MORE_RECORDS,
	loadMoreText: SDSC.i18n.text.community.plugin.ListPaging.LOAD_MORE_TEXT,

	onStoreChange: function (list, store) {
		this.bindStore(store);
		var me = this;

		if (store && store.pageSize) {
			var loadMoreEl = this.cmp.down('[cls=x-listpaging]'),

				listLayout = this.cmp.getLayout().type;
			loadMoreEl.addCls('sdsc-paging-el');

			// loadMoreEl.addCls('load-more-el-20-margin-box');

			if (listLayout === 'float') {
				this.cmp.on('refresh', function () {
					var listWidth = me.cmp.el.dom.getBoundingClientRect().width;
					// set width of "load more" button to list width to ensure that "load more" button
					// does not fit at the end of line and will be rendered to new line
					loadMoreEl.addCls('load-more-el-20-margin-float');
					loadMoreEl.setWidth(listWidth);
				}, this, { single: true })
			} else {
				this.cmp.on('refresh', function () {
					// set width of "load more" button to list width to ensure that "load more" button
					// does not fit at the end of line and will be rendered to new line
					loadMoreEl.addCls('load-more-el-20-margin-box');
				}, this, { single: true })
			}

			this.setLoadMoreText(store.pageSize + ' ' + SDSC.i18n.text.community.plugin.ListPaging.LOAD_MORE_TEXT);

			store.on('load', function (store, data) {
				var storeTotalItemCount = store.count(),
					itemsToLoad = store.totalCount - storeTotalItemCount,
					count = itemsToLoad < store.pageSize ? itemsToLoad : store.pageSize;

				if (data) {
					if (storeTotalItemCount < store.getTotalCount() && data.length) {
						me.setLoadMoreText(count + ' ' + SDSC.i18n.text.community.plugin.ListPaging.LOAD_MORE_TEXT)
					}
				}
			});

			store.on('beforesort', function (store, sorters, eOpts) {
				var lastSorters = (store.lastOptions) ? store.lastOptions.sorters : null;

				if (!lastSorters) {
					return;
				}
				if (lastSorters.length !== sorters.length) {
					store.sortersChanged = true;
				} else {
					for (var i = 0; i < sorters.length; i++) {
						if (sorters[i].getId() !== lastSorters[i].getId() || sorters[i].getDirection() !== lastSorters[i].getDirection()) {
							store.sortersChanged = true;
							break;
						}
					}
				}
			});

			store.updatePageSize = function (newVal) {
				var storeTotalItemCount = store.count(),
					itemsToLoad = store.totalCount - storeTotalItemCount,
					count = itemsToLoad < newVal ? itemsToLoad : newVal;

				if (storeTotalItemCount < store.getTotalCount()) {
					me.setLoadMoreText(count + ' ' + SDSC.i18n.text.community.plugin.ListPaging.LOAD_MORE_TEXT)
				}
			};
		}
	},

	onStoreBeforeLoad: function (store, operations) {
		if (store.sortersChanged) {
			operations.setPage(1);
			operations.setStart(0);
			store.sortersChanged = false;
		}
		this.callParent(arguments);
	}

});
