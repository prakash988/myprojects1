/**
 * ContactBrowseTab
 *
 * @author Sreeraj Rajappan
 * @since 12-12-2017
 */
Ext.define('PSAFS.view.contact.ContactBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsContactBrowseTab',

	requires: [
		'BC.component.grid.BrowseGridPanel',
		'BC.utils.BehaviorUtils',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.view.common.component.contact.ContactRowExpanderPlugin',
		'PSAFS.view.common.contact.ContactGridColumnUtils',
		'PSAFS.view.common.contact.NewContactDialog',
		'PSAFS.view.contact.ContactBrowseTabController',
		'PSAFS.view.contact.ContactBrowseTabViewModel',
		'PSAFS.view.contact.ContactDetailTab',
		'PSAFS.view.customer.CustomerDetailTab',
		'PSAFS.view.dealer.DealerDetailTab'
	],

	viewModel: { type: 'psafsContactBrowseTabViewModel' },
	controller: 'psafsContactBrowseTabController',

	getContactDetailTabConfig: function () {
		return { xtype: 'psafsContactDetailTab' };
	},

	getCustomerDetailTabConfig: function () {
		return { xtype: 'psafsCustomerDetailTab' };
	},

	getDealerDetailTabConfig: function () {
		return { xtype: 'psafsDealerDetailTab' };
	},

	lazyItems: [{
		xtype: 'psafsNewContactDialog',
		lazyConfigName: 'newContactDialog'
	}],

	title: PSAFS.i18n.text.contact.title.CONTACTS,

	layout: 'fit',

	listeners: {
		activate: 'onActivateRefresh'
	},

	bbar: [
		'->',
		PSAFS.component.Button.createButtonEdit({
			handler: 'onEdit',
			behavior: BC.utils.BehaviorUtils.behaviors.ENABLED,
			bind: {
				behavior: '{editBtnBehavior}'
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
		})
	],
	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: 'later',
			bind: {
				store: '{gridStore}',
				selection: '{selectedRecord}',
				gridConfig: '{gridConfig}'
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