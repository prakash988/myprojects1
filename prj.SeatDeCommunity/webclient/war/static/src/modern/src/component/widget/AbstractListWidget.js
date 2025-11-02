/**
 *
 * @author adam.dressler
 * @since 28.11.2018
 */
Ext.define('SDSC.component.widget.AbstractListWidget', {
	extend: 'SDSC.component.widget.AbstractWidget',
	alias: 'widget.sdscAbstractListWidget',

	config: {
		widgetStore: null
	},

	requires: [
		'Ext.layout.Float',
		'Ext.layout.VBox'
	],

	uses: [
		'BC.utils.CommonUtils',
		'SDSC.i18n'
	],

	layout: {
		type: 'vbox',
		align: 'stretch'
	},

	items: [
		{
			xtype: 'container',
			cls: 'list-item-container',
			layout: {
				type: 'float'
			}
		}
	],

	listeners: {
		refresh: function () {
			this.updateWidgetStore();
		}
	},

	constructor: function () {
		this.callParent(arguments);
		var me = this;
		this.down('[cls=list-item-container]').onAfter('add', function (widget, newItem) {
			var store = me.getWidgetStore();

			if (store.currentPage > 1) {
				if (store.count() - 1 === widget.items.items.length
					|| store.totalCount + 2 === widget.items.items.length) {

					newItem.onAfter('painted', function () {
						if (!Ext.ieVersion) {
							document.getElementById(widget.newItem.el.dom.id).scrollIntoView(true);
						}
					})
				}

				if (newItem.isLast) {
					widget.newItem = newItem;
				}
			}
		});
	},

	getStoreListeners: function () {
		return {
			beforeload: this.onStoreBeforeLoad,
			responseData: this.onResponseData,
			load: this.onStoreLoad,
			scope: this
		}
	},

	updateWidgetStore: function (widgetStore) {
		widgetStore = widgetStore || this.getWidgetStore();

		if (widgetStore && widgetStore.setListeners) {
			widgetStore.setListeners(this.getStoreListeners());
		}

		var params = this.getWidgetContextData() || {};

		params = { params: params };

		if (widgetStore) {
			widgetStore.reload(params);
		}
	},

	onStoreBeforeLoad: function (store, operation) {
		// this.setLoading();
		if (this.keepItems) {
			// this.scrollPos = this.getScrollable().getPosition();
		} else {
			operation.setPage(store.currentPage = 1);
			operation.setStart(0);
			// this.scrollPos = { x: 0, y: 0 };
		}
	},

	btn: undefined,
	keepItems: false,
	scrollPos: null,

	/**
	 * @private
	 */
	loadMoreBtn: null,

	onStoreLoad: function (store, records) {
		var me = this;

		if (!this.loadMoreBtn) {
			this.loadMoreBtn = this.add({
				xtype: 'button',
				ui: 'white',
				margin: 20,
				width: undefined,
				handler: this.onLoadMore.bind(me, store)
			});
		}

		BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
			if (!records) {
				return;
			}

			var recordCount = records.length,
				storeTotalItemCount = store.count(),
				itemsToLoad = store.totalCount - storeTotalItemCount,
				count = itemsToLoad < store.pageSize ? itemsToLoad : store.pageSize,
				listItemsContainer = this.down('[cls=list-item-container]'),
				i = 0;

			this.btn = null;

			if (!this.keepItems) {
				listItemsContainer.removeAll();
			}

			this.keepItems = false;

			for (var i = 0; i < recordCount; i++) {
				if (i === 0) {
					var newItem = this.getRecordComponent(records[i], i, recordCount);
					newItem.isLast = true;
					var newLine = listItemsContainer.add(newItem);
					me.lastRow = newLine;
				} else {
					listItemsContainer.add(this.getRecordComponent(records[i], i, recordCount));
				}
			}

			if (storeTotalItemCount < store.getTotalCount() && records.length) {
				me.loadMoreBtn.setDisabled(false);
				me.loadMoreBtn.setText(count + ' ' + SDSC.i18n.text.community.plugin.ListPaging.LOAD_MORE_TEXT)
			} else {
				me.loadMoreBtn.setDisabled(true);
				me.loadMoreBtn.setText(SDSC.i18n.text.community.plugin.ListPaging.NO_MORE_RECORDS)
			}
		}, this);
	},

	onLoadMore: function (store) {
		this.keepItems = true;
		this.newItem = {};
		store.nextPage({ addRecords: true, params: this.getWidgetContextData() });
	},

	/**
	 *Returns config for listed component
	 *
	 * @param {Ext.data.Model} record instance of record loaded via component store
	 */
	getRecordComponent: function (record) {
		throw 'This is abstract method! It must be overriden in child class!';
	},

	onResponseData: function (store, data) {

	}
});