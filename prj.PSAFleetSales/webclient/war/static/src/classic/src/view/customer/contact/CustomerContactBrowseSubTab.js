/**
 * CustomerContactBrowseTab
 *
 * @author Sreeraj Rajappan
 * @since 15-12-2017
 */
Ext.define('PSAFS.view.customer.contact.CustomerContactBrowseSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.psafsCustomerContactBrowseSubTab',

	requires: [
		'BC.component.grid.BrowseGridPanel',
		'BC.utils.BehaviorUtils',
		'Ext.toolbar.Separator',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.contact.ContactBrowseViewOTOModel',
		'PSAFS.view.common.component.contact.ContactRowExpanderPlugin',
		'PSAFS.view.common.contact.ContactGridColumnUtils',
		'PSAFS.view.common.contact.NewContactDialog',
		'PSAFS.view.customer.contact.CustomerContactBrowseSubTabController',
		'PSAFS.view.customer.contact.CustomerContactBrowseSubTabViewModel'
	],

	uses: [
		'PSAFS.view.contact.ContactDetailTab'
	],

	controller: 'psafsCustomerContactBrowseSubTabController',
	viewModel: {
		type: 'psafsCustomerContactBrowseSubTabViewModel'
	},

	lazyItems: [{
		xtype: 'psafsNewContactDialog',
		lazyConfigName: 'newContactDialog'
	}],

	getContactDetailTabConfig: function () {
		return { xtype: 'psafsContactDetailTab' };
	},

	layout: 'fit',

	listeners: {
		activate: 'onActivateRefresh'
	},

	title: PSAFS.i18n.text.contact.title.CONTACTS,

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: 'later',
			pagingConfig: {
				buttons: [
					PSAFS.component.Button.createButtonEdit({
						handler: 'onEdit',
						behavior: BC.utils.BehaviorUtils.behaviors.ENABLED,
						bind: {
							behavior: '{editButtonBehavior}'
						}
					}),
					PSAFS.component.Button.createButtonNew({
						handler: 'onCreatePlannedContact',
						text: PSAFS.i18n.text.contact.btn.CREATEPLANNEDCONTACT,
						behavior: BC.utils.BehaviorUtils.behaviors.ENABLED,
						bind: {
							behavior: '{createBtnBehavior}'
						}
					}),
					PSAFS.component.Button.createButtonNew({
						handler: 'onCreateClosedContact',
						iconCls: 'fa fa-check',
						highlight: true,
						text: PSAFS.i18n.text.contact.btn.CREATECLOSEDCONTACT,
						behavior: BC.utils.BehaviorUtils.behaviors.ENABLED,
						bind: {
							behavior: '{createBtnBehavior}'
						}
					}),
					PSAFS.component.Button.createButtonDetail({
						handler: 'onBtnDetail',
						disabled: true,
						bind: {
							disabled: '{!selectedRecord}'
						}
					}),
					'-'
				],
				prependButtons: true
			},
			bind: {
				store: '{gridStore}',
				selection: '{selectedRecord}',
				gridConfig: '{gridConfigCode}'
			},
			flex: 1,
			listeners: {
				itemdblclick: 'onBtnDetail'
			},
			exportConfig: {
				permissionFieldName: PSAFS.modelGen.contact.ContactBrowseViewOTOModel.metadata.contactListExportPermissionLevel.name
			},
			plugins: [PSAFS.view.common.component.contact.ContactRowExpanderPlugin.getContactRowExpanderPlugin()],
			columns: PSAFS.view.common.contact.ContactGridColumnUtils.getAllColumns()
		}
	]
});