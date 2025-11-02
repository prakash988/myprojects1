/**
 * Structure Planning Level Dialog Model
 *
 * @author bretislav.kindl
 * @since 24.10.2023
 */
Ext.define('SDBP.view.admin.customerCategory.detail.structurePlanningLevelDialog.StructurePlanningLevelDialogModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdbpStructurePlanningLevelDialogModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.store.KeyValueStore',
		'Ext.data.TreeStore',
		'Ext.data.proxy.Ajax',
		'Ext.data.reader.Json',
		'SDBP.modelGen.admin.customer.CustomerCategoryStructurePlanningLevelTreeItemOTOModel'
	],

	stores: {
		dataSourceListStore: {
			type: 'bcKeyValueStore',
			url: 'admin/customerCategory/readAvailableDataSourceList.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					customerCategoryStructureId: '{customerCategoryStructureId}'
				}
			}
		},
		structurePlanningTreeStore: Ext.create('Ext.data.TreeStore', {
			fields: [
				{
					name: 'id',
					mapping: SDBP.modelGen.admin.customer.CustomerCategoryStructurePlanningLevelTreeItemOTOModel.metadata.customerCategoryId.name
				},
				{
					name: 'checked',
					mapping: SDBP.modelGen.admin.customer.CustomerCategoryStructurePlanningLevelTreeItemOTOModel.metadata.planningLevel.name,
					defaultValue: false
				}],
			proxy: {
				type: 'ajax',
				url: 'admin/customerCategory/readCustomerCategoryStructurePlanningLevelList.json',
				reader: {
					type: 'json',
					rootProperty: function (data) {
						return data.data || data.children;
					}
				}
			},
			root: {
				text: 'data',
				expanded: true
			},
			listeners: {
				'beforeload': function( store, operation, eOpts ){
					if(Object.keys(operation.getParams()).length === 0){
						return false;
					}
				},
				'load': 'onStoreLoad'
			}
		})
	},

	data: {
		dataSourceType: null
	}
});