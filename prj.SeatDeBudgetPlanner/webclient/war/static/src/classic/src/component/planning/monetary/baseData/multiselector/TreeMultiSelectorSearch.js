/**
 * Tree MultiSelector Search component
 *
 * @author Vivek.gn
 * @since 12-05-2020
 */
Ext.define('SDBP.component.planning.monetary.baseData.multiselector.TreeMultiSelectorSearch', {
	extend: 'BC.component.multiselector.MultiSelectorSearch',
	alias: 'widget.sdbpTreeMultiSelectorSearch',


	requires: [
		'Ext.data.TreeStore',
		'Ext.data.proxy.Ajax',
		'Ext.data.reader.Json',
		'Ext.tree.Panel',
		'SDBP.component.planning.monetary.baseData.multiselector.CustomerCategoryTreeColumn',
		'SDBP.modelGen.planning.monetary.action.AvailableCustomerCategoryItemOTOModel'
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

	initComponent: function(grid) {
		var searchGrid;

		this.setHeight(550);

		this.store = Ext.create('Ext.data.TreeStore', {
			fields: [
				{
					name: 'id', mapping: SDBP.modelGen.planning.monetary.action.AvailableCustomerCategoryItemOTOModel.metadata.customerCategoryId.name
				},
				{
					name: 'leaf',
					convert: function (value, record) {
						var childrenList = record.get(SDBP.modelGen.planning.monetary.action.AvailableCustomerCategoryItemOTOModel.metadata.childrenList.name);

						if (Ext.isEmpty(childrenList) && childrenList !== undefined) {
							return true;
						} else {
							return false;
						}
					}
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
					volumeBasisVersionId: null
				},
				reader: {
					type: 'json',
					rootProperty: function(data) {
						return data.data || data.childrenList
					}
				}
			},
			root: {
				text: 'data',
				expanded: true
			},

			listeners: {
				beforeload: {fn: this.beforeLoadParams, scope: this}
			}
		});

		this.callParent(arguments);

		searchGrid = this.down('[reference=searchGrid]');


		this.getStore().on('load', function(store) {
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

	onAfterRendered: function(cmp) {
		cmp.expandAll();
	},

	beforeLoadParams: function(store, ops, opts) {
		var me = this,
			extraParams = me.getExtraParams(),
			storeExtraParams = store.getProxy().getExtraParams();

		storeExtraParams.planningYearId = extraParams.planningYear.id;
		storeExtraParams.dataSourceType = extraParams.dataSourceType.id;
		storeExtraParams.volumeBasisVersionId = extraParams.volumeBasisVersion.id ? extraParams.volumeBasisVersion.id : extraParams.volumeBasisVersion;
	},

	makeItems: function () {
		return [{
			xtype: 'treepanel',
			reference: 'searchGrid',
			cls: 'noIconTree',
			displayField: SDBP.modelGen.planning.monetary.action.AvailableCustomerCategoryItemOTOModel.metadata.customerCategoryName.name,
			collapsed: false,
			rootVisible: false,
			viewConfig: {
				listeners: {
					refresh: function(gridview) {
						this.up('sdbpTreeMultiSelectorSearch').addYellowClsToAllChecked(gridview.getChecked());
					},
					celldblclick: function() {
						return false;
					}
				}
			},
			columns: [
				{
					xtype: 'sdbpCustomTreeColumn',
					flex: 2,
					dataIndex: 'customerCategoryName'
				}
			],
			listeners: {
				checkchange: function(node, checked, e, eOpts) {
					if(node.getData().selectable === false) {
						return;
					} else {
						this.up().checkchange(node, checked, e, eOpts);
					}
				},
				beforeitemcollapse: function() {
					return false;
				}
			}
		}];
	},

	selectRecords: function(records) {
		var searchGrid = this.lookupReference('searchGrid');

		for(var i = 0 ; i < records.length ; i++) {
			var selectionNode = searchGrid.getStore().getNodeById(records[i].getId());

			if(!Ext.isEmpty(selectionNode)) {
				selectionNode.set('checked', true);
				searchGrid.getView().addRowCls(searchGrid.getStore().indexOf(selectionNode), 'yellowBackgroudRow');
				this.recursivelyAddYellowClsToParentNodes(selectionNode);
			}
		}
	},

	deselectRecords: function(records) {
		var searchGrid = this.lookupReference('searchGrid');

		for(var i = 0 ; i < records.length ; i++) {
			var selectionNode = searchGrid.getStore().getNodeById(records[i].getId());

			if(!Ext.isEmpty(selectionNode)) {
				selectionNode.set('checked', false);
			}
		}
	},

	checkchange: function(node, checked, e, eOpts) {
		var owner = this.owner,
			store = owner.getStore(),
			data = store.data,
			searchGrid = this.down('[reference=searchGrid]'),
			checkedRecords = searchGrid.getChecked(),
			remove = 0,
			map = {},
			add, i, id, record;

		if(checked === true) {
			for(var i = 0 ; i < node.childNodes.length ; i++) {
				node.childNodes[i].cascadeBy(function(rec, idx, searchGrid) {
					var searchGrid = this.down('[reference=searchGrid]');

					rec.set('checked', false);
					searchGrid.getView().removeRowCls(searchGrid.getStore().indexOf(rec), 'lightYellowBackgroudRow');
					searchGrid.getView().removeRowCls(searchGrid.getStore().indexOf(rec), 'yellowBackgroudRow');
				}, this);
			}
			this.uncheckParentNodes(node.parentNode);
			searchGrid.getView().addRowCls(searchGrid.getStore().indexOf(node), 'yellowBackgroudRow');
			this.recursivelyAddYellowClsToParentNodes(node);
		} else {
			searchGrid.getView().removeRowCls(searchGrid.getStore().indexOf(node), 'yellowBackgroudRow');
			this.recursivelyRemoveYellowClsToParentNodes(node);
			this.addYellowClsToAllChecked(checkedRecords);
		}

		data = store.data;
		checkedRecords = searchGrid.getChecked();

		for (i = checkedRecords.length; i--;) {
			record = checkedRecords[i];
			id = record.id;
			map[id] = record;

			if (!data.containsKey(id)) {
				record.data.text = record.getData().customerCategoryName;
				(add || (add = [])).push(owner.convertSearchRecord(record));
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

	recursivelyAddYellowClsToParentNodes: function(node) {
		var me = this,
			searchGrid = me.down('[reference=searchGrid]');

		if (node.getId() !== 'root') {
			searchGrid.getView().addRowCls(searchGrid.getStore().indexOf(node), node.isLeaf() ? 'lightYellowBackgroudRow' : 'yellowBackgroudRow');
			me.recursivelyAddYellowClsToParentNodes(node.parentNode)
		}
	},

	recursivelyRemoveYellowClsToParentNodes: function(node) {
		var me = this,
			searchGrid = me.down('[reference=searchGrid]');

		if (node.getId() !== 'root') {
			searchGrid.getView().removeRowCls(searchGrid.getStore().indexOf(node), node.isLeaf() ? 'lightYellowBackgroudRow' : 'yellowBackgroudRow');
			this.recursivelyRemoveYellowClsToParentNodes(node.parentNode)
		}
	},

	addYellowClsToAllChecked: function(checkedRecords) {
		for(var i = 0 ; i < checkedRecords.length ; i++) {
			this.recursivelyAddYellowClsToParentNodes(checkedRecords[i])
		}
	},

	uncheckParentNodes: function(node) {
		if (node.getId() !== 'root') {
			node.set('checked', false);
			this.uncheckParentNodes(node.parentNode);
		}
	},

	hideDockedItemsOnFocus: function() {
		this.down('[reference=searchField]').setHidden(true);
	}
});