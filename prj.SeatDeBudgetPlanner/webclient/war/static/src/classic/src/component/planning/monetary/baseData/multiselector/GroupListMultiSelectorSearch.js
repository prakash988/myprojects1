/**
 * Group List MultiSelector Search Component
 *
 * @author Vivek.gn
 * @since 27-05-2020
 */
Ext.define('SDBP.component.planning.monetary.baseData.multiselector.GroupListMultiSelectorSearch', {
	extend: 'BC.component.multiselector.MultiSelectorSearch',
	alias: 'widget.sdbpGroupListMultiSelectorSearch',

	requires: [
		'Ext.data.TreeStore',
		'Ext.data.proxy.Ajax',
		'Ext.data.reader.Json',
		'Ext.tree.Panel',
		'SDBP.modelGen.planning.monetary.action.AvailableCarModelItemOTOModel'
	],

	config: {
		/**
		 * @cfg {String} searchUrl
		 * URL to get data for multiselect component
		 */
		searchUrl: null,

		/**
		 * @cfg {Object} extraParams
		 * Defines the additional parameters required for multiselect store to get data (planningYear, volumeBasisVersion)
		 *
		 */
		extraParams: null
	},

	initComponent: function (grid) {
		var searchGrid;

		this.setHeight(500);

		this.store = Ext.create('Ext.data.TreeStore', {
			fields: [
				{
					name: 'id',
					mapping: SDBP.modelGen.planning.monetary.action.AvailableCarModelItemOTOModel.metadata.itemIdentifier.name
				},
				{
					name: 'checked',
					defaultValue: false
				}],
			proxy: {
				type: 'ajax',
				url: this.searchUrl,
				extraParams: {
					planningYearId: null,
					volumeBasisVersionId: null,
					promoteActionCarBrand: null
				},
				reader: {
					type: 'json',
					rootProperty: function (data) {
						return data.data || data.childrenList
					}
				}
			},
			root: {
				text: 'data',
				expanded: true
			},

			listeners: {
				beforeload: { fn: this.beforeLoadParams, scope: this }
			}
		});

		this.callParent(arguments);

		searchGrid = this.down('[reference=searchGrid]');


		this.getStore().on('load', function (store) {
			var me = this,
				searchGrid = me.down('[reference=searchGrid]'),
				records;

			searchGrid.setStore(Ext.data.StoreManager.lookup(store));
			searchGrid.expandAll();
			records = me.getOwnerStore().getRange();
			for (i = records.length; i--;) {
				records[i] = me.owner.convertSelectionRecord(records[i]);
			}
			me.selectRecords(records);
		}, this);

		this.down('[reference=searchField]').setHidden(true);
		searchGrid.on('afterrender', this.onAfterRendered, this);
	},

	onAfterRendered: function (cmp) {
		cmp.expandAll();
	},

	beforeLoadParams: function (store, ops, opts) {
		var me = this,
			extraParams = me.getExtraParams(),
			storeExtraParams = store.getProxy().getExtraParams();

		storeExtraParams.planningYearId = extraParams.planningYear.id;
		storeExtraParams.dataSourceType = extraParams.dataSourceType.id;
		storeExtraParams.volumeBasisVersionId = extraParams.volumeBasisVersion.id ? extraParams.volumeBasisVersion.id : extraParams.volumeBasisVersion;
		storeExtraParams.promoteActionCarBrand = extraParams.promoteActionCarBrand.id ? extraParams.promoteActionCarBrand.id : extraParams.promoteActionCarBrand;
	},

	makeItems: function () {
		return [{
			xtype: 'treepanel',
			reference: 'searchGrid',
			cls: 'noIconTree',
			displayField: SDBP.modelGen.planning.monetary.action.AvailableCarModelItemOTOModel.metadata.itemName.name,
			collapsed: false,
			checkPropagation: 'both',
			rootVisible: false,
			listeners: {
				checkchange: function (node, checked, e, eOpts) {
					this.up().checkchange(node, checked, e, eOpts);
				}
			}
		}];
	},

	selectRecords: function (records) {
		var searchGrid = this.lookupReference('searchGrid');

		for (var i = 0; i < records.length; i++) {
			var selectionNode = searchGrid.getStore().getNodeById(records[i].getId());

			if (!Ext.isEmpty(selectionNode)) {
				selectionNode.set('checked', true);
			}
		}
	},

	deselectRecords: function (records) {
		var searchGrid = this.lookupReference('searchGrid');

		for (var i = 0; i < records.length; i++) {
			var selectionNode = searchGrid.getStore().getNodeById(records[i].getId());

			if (!Ext.isEmpty(selectionNode)) {
				selectionNode.set('checked', false);
			}
		}
	},

	checkchange: function (node, checked, e, eOpts) {
		var owner = this.owner,
			store = owner.getStore(),
			data = store.data,
			searchGrid = this.down('[reference=searchGrid]'),
			checkedRecords = searchGrid.getChecked(),
			remove = 0,
			map = {},
			add, i, id, record;

		for (i = checkedRecords.length; i--;) {
			record = checkedRecords[i];
			id = record.id;
			map[id] = record;

			if (!data.containsKey(id)) {
				if(record.get(SDBP.modelGen.planning.monetary.action.AvailableCarModelItemOTOModel.metadata.carModel.name) === true) {
					record.data.text = record.getData().itemName;
					(add || (add = [])).push(owner.convertSearchRecord(record));
				}
			}
		}

		for (i = data.length; i--;) {
			record = data.getAt(i);

			if (!map[record.id]) {
				(remove || (remove = [])).push(record);
			}
		}

		if (add || remove) {
			data.splice(data.length, remove, add);
		}
	},

	hideDockedItemsOnFocus: function() {
		this.down('[reference=searchField]').setHidden(true);
	}
});