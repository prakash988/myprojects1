/**
 * Protocol Request Solicitation Sub Tab
 *
 * @author bretislav.kindl
 * @since 01.11.2022
 */
Ext.define('PSAFS.view.protocol.detail.request.subTabs.solicitation.ProtocolRequestSolicitationSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.psafsProtocolRequestSolicitationSubTab',

	requires: [
		'BC.component.form.DisplayField',
		'BC.component.form.TextArea',
		'BC.component.grid.GridPanel',
		'BC.modelGen.KeyValueOTOModel',
		'BC.utils.ClassicGridUtils',
		'Ext.container.Container',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.panel.Panel',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.request.ProtocolRequestContactPersonItemOTOModel',
		'PSAFS.modelGen.protocol.request.ProtocolRequestSolicitationCarPoolTotalCountDataOTOModel',
		'PSAFS.view.protocol.detail.request.subTabs.solicitation.ProtocolRequestSolicitationSubTabController',
		'PSAFS.view.protocol.detail.request.subTabs.solicitation.ProtocolRequestSolicitationSubTabModel'
	],


	viewModel: { type: 'psafsProtocolRequestSolicitationSubTabModel' },
	controller: /*  */ 'psafsProtocolRequestSolicitationSubTabController',

	title: PSAFS.i18n.text.view.protocol.detail.request.subTabs.solicitation.ProtocolRequestSolicitationSubTab.TITLE,

	listeners: {
		render: 'onRefresh',

	},

	scrollable: true,
	layout: {
		type: 'vbox',
		align: 'stretch'
	},
	defaults: {
		collapsible: true,
		border: 1,
		cls: 'solicitation',
		margin: '16 0 8 8',
	},

	items: [
		{
			xtype: 'bcGridPanel',
			title: PSAFS.i18n.text.protocol.request.grid.title.CONTACTS,
			reference: 'contactPanel',
			gridConfig: null,
			sortableColumns: false,
			enableColumnMove: false,
			enableColumnHide: false,
			collapsed: true,
			bind: {
				store: '{requestContactPersonGridStore}'
			},
			columns: function () {
				const getCol = BC.utils.ClassicGridUtils.getColumnByType,
					metaData = PSAFS.modelGen.protocol.request.ProtocolRequestContactPersonItemOTOModel.metadata;

				return [
					getCol({
						text: PSAFS.i18n.text.protocol.request.grid.contacts.column.title.SALUTATION,
						metadata: metaData.salutation,
						width: 100,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.protocol.request.grid.contacts.column.title.NAME,
						metadata: metaData.name,
						flex: 1,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.protocol.request.grid.contacts.column.title.JOB_NAME,
						metadata: metaData.jobName,
						flex: 1,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.protocol.request.grid.contacts.column.title.PHONE,
						metadata: metaData.phone,
						flex: 1,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.protocol.request.grid.contacts.column.title.MOBILE,
						metadata: metaData.mobile,
						flex: 1,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.protocol.request.grid.contacts.column.title.EMAIL,
						metadata: metaData.email,
						flex: 2,
						cellTooltip: true
					})
				]
			}
		},
		{

			xtype: 'panel',
			title: PSAFS.i18n.text.view.protocol.detail.request.subTabs.solicitation.ProtocolRequestSolicitationSubTab.panel.carPoolPanel.TITLE,
			cls: 'solicitation',
			minWidth: 800,
			bind: {
				hidden: '{!solicitationData.carPoolData}'
			},
			layout: {
				type: 'hbox',
			},

			items: [
				{
					xtype: 'component',
					bind: {
						html: '{carPoolGridHtml}'
					},
				},
				PSAFS.component.Button.createButtonRefresh({
					text: PSAFS.i18n.text.view.protocol.detail.request.subTabs.solicitation.ProtocolRequestSolicitationSubTab.panel.carPoolPanel.button.TEXT,
					margin: '80 0 0 24',
					bind: {
						permissionLevel: '{solicitationData.carPoolData.carPoolTotalCountData.'
							+ PSAFS.modelGen.protocol.request.ProtocolRequestSolicitationCarPoolTotalCountDataOTOModel.metadata.protocolRequestSolicitationCarPoolTotalCountModificationPermissionLevel.name + '}'
					},
					listeners: {
						click: 'onCarPoolTotalCountModificationClick'
					}
				}),
				{
					xtype: 'bcDisplayField',
					fieldStyle: 'font-weight: bolder;',
					fieldLabel: PSAFS.i18n.text.view.protocol.detail.request.subTabs.solicitation.ProtocolRequestSolicitationSubTab.panel.carPoolPanel.originalCarPoolTotalCount.FIELDLABEL,
					bind: {
						value: '{solicitationData.carPoolData.carPoolTotalCountData.'
							+ PSAFS.modelGen.protocol.request.ProtocolRequestSolicitationCarPoolTotalCountDataOTOModel.metadata.originalCarPoolTotalCount.name + '}',

						permissionLevel: '{solicitationData.carPoolData.carPoolTotalCountData.'
							+ PSAFS.modelGen.protocol.request.ProtocolRequestSolicitationCarPoolTotalCountDataOTOModel.metadata.protocolRequestSolicitationCarPoolTotalCountModificationPermissionLevel.name + '}'
					},
					labelWidth: 270,
					margin: '80 0 0 24'
				},
				{
					xtype: 'bcDisplayField',
					fieldStyle: 'font-weight: bolder;',
					fieldLabel: PSAFS.i18n.text.view.protocol.detail.request.subTabs.solicitation.ProtocolRequestSolicitationSubTab.panel.carPoolPanel.carPoolTotalCount.FIELDLABEL,
					bind: {
						value: '{solicitationData.carPoolData.carPoolTotalCountData.'
							+ PSAFS.modelGen.protocol.request.ProtocolRequestSolicitationCarPoolTotalCountDataOTOModel.metadata.carPoolTotalCount.name + '}',

						permissionLevel: '{solicitationData.carPoolData.carPoolTotalCountData.'
							+ PSAFS.modelGen.protocol.request.ProtocolRequestSolicitationCarPoolTotalCountDataOTOModel.metadata.protocolRequestSolicitationCarPoolTotalCountModificationPermissionLevel.name + '}'
					},
					labelWidth: 230,
					margin: '80 0 0 24'
				}
			],

		},

		{
			xtype: 'panel',
			title: PSAFS.i18n.text.view.protocol.detail.request.subTabs.solicitation.ProtocolRequestSolicitationSubTab.panel.externalCarPoolPanel.TITLE,
			cls: 'solicitation',
			bind: {
				html: '{externalCarPoolGridHtml}',
				hidden: '{!solicitationData.externalCarPoolData}'
			},
			minWidth: 800
		}
	],
	dockedItems: [
		{
			xtype: 'container',
			margin: '16 8 8 12',
			dock: 'right',
			items: [
				{
					xtype: 'bcGridPanel',
					title: PSAFS.i18n.text.protocol.request.grid.title.ATTACHMENTS,
					reference: 'attachmentPanel',
					autoScroll: true,
					sortable: false,
					sortableColumns: false,
					enableColumnMove: false,
					enableColumnResize: false,
					collapsible: true,
					collapsed: true,
					border: 1,
					cls: 'solicitation',
					bind: {
						store: '{documentListStore}'
					},
					width: 400,
					columns: function () {
						const m = BC.modelGen.KeyValueOTOModel.metadata,
							getCol = BC.utils.ClassicGridUtils.getColumnByType;

						return [
							getCol({
								text: PSAFS.i18n.text.protocol.request.grid.title.attachments.column.TEXT,
								metadata: m.text,
								flex: 1,
								renderer: 'documentNameRenderer'
							})
						]
					}
				},
				{
					xtype: 'bcTextArea',
					fieldLabel: PSAFS.i18n.text.view.protocol.detail.request.subTabs.solicitation.ProtocolRequestSolicitationSubTab.field.COMMENT,
					fieldLabelStyle: 'font-weight: strong',
					labelAlign: 'top',
					readOnly: true,
					bind: {
						value: '{solicitationData.comment}'
					},
					width: 400,
					height: 200
				}
			]
		}
	]

});