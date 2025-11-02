/**
 *  Abstract class for list widgets with dynamicly data looding via store. Sub-classes are expected, at the very least, to implement the getRecordComponent method
 *
 * @author simon.kohout
 * @since 02.06.2017
 */
Ext.define('SDSC.component.common.AbstractListWidget', {
	extend: 'SDSC.component.common.Widget',
	alias: 'widget.sdscAbstractListWidget',

	mixins: ['Ext.util.StoreHolder'],

	requires: [
		'Ext.layout.container.VBox'
	],

	uses: [
		'BC.utils.CommonUtils',
		'Ext.button.Button',
		'SDSC.i18n'
	],

	scrollable: true,
	
	layout: {
		type: 'vbox',
		align: 'stretch'
	},

	getStoreListeners: function () {
		return {
			beforeload: this.onStoreBeforeLoad,
			load: this.onStoreLoad,
			scope: this
		}
	},

	onStoreBeforeLoad: function (store, operation) {
		this.setLoading();
		if (this.keepItems) {
			this.scrollPos = this.getScrollable().getPosition();
		}
		else {
			operation.setPage(store.currentPage = 1);
			operation.setStart(0);
			this.scrollPos = { x: 0, y: 0 };
		}
	},

	btn: undefined,
	keepItems: false,
	scrollPos: null,

	onStoreLoad: function (store, records) {

		BC.utils.CommonUtils.doWithSuspendedLayouts(function () {

			if (!records) {
				return;
			}

			var recordCount = records.length,
				totalRecordCount = (store.currentPage - 1) * store.pageSize + recordCount,
				storeTotalCount = store.getTotalCount(),
				i = 0;

			if (!this.keepItems) {
				this.remove(this.btn, false);
				this.removeAll();
			}
			this.keepItems = false;

			for (; i < recordCount; i++) {
				this.add(this.getRecordComponent(records[i]));
			}

			if (totalRecordCount && store.getTotalCount && totalRecordCount < storeTotalCount) {

				this.btn = this.add(this.btn || {
					xtype: 'button',
					margin: '20 0 0 0',
					text: SDSC.i18n.text.KEY51,
					iconCls: 'fa fa-chevron-circle-down',
					handler: this.onLoadMore.bind(this, store)
				});

				this.btn.show();
			}
			else if (this.btn) {
				this.btn.hide();
			}

			this.setLoading(false);
			this.getScrollable().scrollTo(this.scrollPos);

		}, this);
	},

	onLoadMore: function (store) {
		this.keepItems = true;
		store.nextPage({ addRecords: true });
	},

	/**
	 *Returns config for listed component
	 *
	 * @param {Ext.data.Model} record instance of record loaded via component store
	 */
	getRecordComponent: function (record) {
		throw 'This is abstract method! It must be overriden in child class!';
	}
});