/**
 * Structure Planning Level Dialog
 *
 * @author bretislav.kindl
 * @since 24.10.2023
 */
Ext.define('SDBP.view.admin.customerCategory.detail.structurePlanningLevelDialog.StructurePlanningLevelDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.sdbpStructurePlanningLevelDialog',

	requires: [
		'BC.component.Button',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.LocalizedEnumCombo',
		'BC.utils.BehaviorUtils',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'Ext.tree.Column',
		'Ext.tree.Panel',
		'SDBP.EnumMetadata',
		'SDBP.i18n',
		'SDBP.modelGen.admin.customer.CustomerCategoryStructurePlanningLevelTreeItemOTOModel',
		'SDBP.view.admin.customerCategory.detail.structurePlanningLevelDialog.StructurePlanningLevelDialogController',
		'SDBP.view.admin.customerCategory.detail.structurePlanningLevelDialog.StructurePlanningLevelDialogModel'
	],


	viewModel: {
		type: 'sdbpStructurePlanningLevelDialogModel'
	},

	controller: 'sdbpStructurePlanningLevelDialogController',

	title: SDBP.i18n.text.view.admin.customerCategory.detail.structurePlanningLevelDialog.StructurePlanningLevelDialog.TITLE,

	margin: 0,
	padding: 0,

	width: 800,
	closable: false,
	constrain: true,
	modal: true,

	form: {
		xtype: 'bcFormPanel',
		markEditableFields: true,
		trackResetOnLoad: false,
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		defaults: {
			labelWidth: 170,
			margin: '0 0 12 0'
		},
		buttons: [
			'->',
			BC.component.Button.createButtonSave({
				handler: 'onSave',
				formBind: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly

			}),
			BC.component.Button.createButtonClose({
				handler: 'onCloseDialog',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForEditOnly
			})
		],
		items: [
			{
				xtype: 'bcKeyValueCombo',
				fieldLabel: SDBP.i18n.text.view.admin.customerCategory.detail.structurePlanningLevelDialog.StructurePlanningLevelDialog.DATASOURCETYPE,
				labelWidth: 300,
				forceSelection: true,
				editable: false,
				allowBlank: false,
				bind: {
					store: '{dataSourceListStore}',
					value: '{dataSourceType}'
				},
				listeners: {
					change: 'onDataSourceTypeChange'
				}
			},
			{
				xtype: 'treepanel',
				reference: 'structurePlanningLevelGrid',
				cls: 'noIconTree structurePlanningLevelGrid',
				maxHeight: 500,
				scrollable: true,
				bind: {
					store: "{structurePlanningTreeStore}"
				},
				displayField: SDBP.modelGen.admin.customer.CustomerCategoryStructurePlanningLevelTreeItemOTOModel.metadata.itemName.name,
				rootVisible: false,
				listeners: {
					checkchange: 'onCheckChange'
				},
				columns: [{
					xtype: 'treecolumn',
					flex: 1,
					dataIndex: SDBP.modelGen.admin.customer.CustomerCategoryStructurePlanningLevelTreeItemOTOModel.metadata.itemName.name,
					renderer: 'columnRenderer'
				}]
			}
		]
	},
});