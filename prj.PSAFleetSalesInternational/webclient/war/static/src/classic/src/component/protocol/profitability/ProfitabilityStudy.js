/**
 * ProfitabilityStudy
 *
 * There are two versions of this component - older and newer design (BL data are the same for both design at this moment)
 *
 * @author petr.darbujan
 * @since 13.07.2021
 */
Ext.define('PSAFS.component.protocol.profitability.ProfitabilityStudy', {
	extend: 'Ext.form.FieldSet',
	alias: 'widget.psafsProfitabilityStudy',

// VERSION 1 - Start

	// requires: [
	// 	'BC.component.form.CheckBox',
	// 	'BC.component.form.DisplayField',
	// 	'BC.component.grid.GridPanel',
	// 	'BC.data.GridStore',
	// 	'BC.utils.ClassicGridUtils',
	// 	'Ext.container.Container',
	// 	'Ext.data.proxy.Memory',
	// 	'Ext.layout.container.Fit',
	// 	'Ext.layout.container.HBox',
	// 	'Ext.layout.container.VBox',
	// 	'Ext.toolbar.Fill',
	// 	'PSAFS.component.Button',
	// 	'PSAFS.i18n',
	// 	'PSAFS.modelGen.protocol.profitability.ProfitabilityStudyDataOTOModel',
	// 	'PSAFS.modelGen.protocol.profitability.ProfitabilityStudyInfoOTOModel',
	// 	'PSAFS.modelGen.protocol.profitability.ProfitabilityStudyItemOTOModel'
	// ],
	//
	// uses: [
	// 	'BC.component.DialogWindow',
	// 	'BC.utils.BehaviorUtils',
	// 	'BC.utils.DateUtils',
	// 	'BC.utils.LinkUtils',
	// 	'BC.utils.RecordUtils'
	// ],
	//
	// config: {
	// 	/**
	// 	 * @cfg {PSAFS.protocol.profitability.ProfitabilityStudyDataOTO}
	// 	 */
	// 	profitabilityStudyData: null,
	//
	// 	protocolId: null,
	//
	// 	protocolRequestId: null,
	//
	// 	changeTimestamp: null,
	//
	// 	minimalized: null
	// },
	//
	// title: PSAFS.i18n.text.component.protocol.profitability.ProfitabilityStudy.TITLE,
	//
	// layout: {
	// 	type: 'hbox'
	// },
	// minHeight: 30,
	// //minWidth: 1690,
	//
	// hidden: true,
	//
	// lazyItems: [
	// 	{
	// 		xtype: 'bcDialogWindow',
	// 		lazyConfigName: 'messageListDialog',
	// 		title: PSAFS.i18n.text.component.protocol.profitability.problemsDialog.TITLE,
	// 		layout: 'fit',
	// 		closeAction: 'hide',
	// 		scrollable: 'y',
	// 		resizable: false,
	// 		closable: false,
	// 		height: 320,
	// 		width: 600,
	// 		bbar: [
	// 			'->',
	// 			PSAFS.component.Button.createButtonClose({
	// 				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll,
	// 				handler: function (button) {
	// 					const component = button.up('psafsProfitabilityStudy'),
	// 						view = component.lookupController().getView();
	//
	// 					component.getMessageListDialog().hide();
	// 					view.unmask();
	// 				}
	// 			})
	// 		],
	// 		items: [
	// 			{
	// 				xtype: 'component',
	// 				bind: {
	// 					data: '{messageList}'
	// 				},
	// 				tpl: new Ext.XTemplate(
	// 					'<tpl for=".">',
	// 					'	<div style="padding: 10px; width: 580px">',
	// 					'		<div style="width: 100%"><span>{[values.messageType.text]}: </span>{[values.messageCode]}</div>',
	// 					'		<div style="border-top: 1px solid #bbb; padding: 2px; width: 100%">{[values.text]}</div>',
	// 					'	</div>',
	// 					'</tpl>'
	// 				)
	// 			}
	// 		]
	// 	}
	// ],
	//
	// items: [
	// 	{
	// 		xtype: 'container',
	// 		layout: {
	// 			type: 'vbox'
	// 		},
	// 		width: 500,
	// 		items: [
	// 			{
	// 				xtype: 'container',
	// 				layout: {
	// 					type: 'hbox'
	// 				},
	// 				width: 500,
	// 				items: [
	// 					{
	// 						xtype: 'bcDisplayField',
	// 						fieldLabel: PSAFS.i18n.text.component.protocol.profitability.ProfitabilityStudy.PROFITABILITYSTUDYCODE,
	// 						metadata: PSAFS.modelGen.protocol.profitability.ProfitabilityStudyInfoOTOModel.metadata.profitabilityStudyCode,
	// 						labelStyle: 'font-weight: bold;',
	// 						width: 300,
	// 						labelWidth: 200,
	// 						renderer: function (value) {
	// 							/** @type {PSAFS.protocol.profitability.ProfitabilityStudyDataOTO} */
	// 							let profitabilityStudyData = this.up('psafsProfitabilityStudy').getProfitabilityStudyData();
	//
	// 							return (profitabilityStudyData && BC.utils.BehaviorUtils.isEnabled(profitabilityStudyData.externalProfitabilityStudyViewingPermissionLevel))
	// 								? BC.utils.LinkUtils.generateLink(value, function () {
	// 									window.open(profitabilityStudyData.currentProfitabilityStudy.externalProfitabilityStudyUrl, 'externalProfitabilityStudy');
	// 								})
	// 								: value;
	// 						},
	// 					},
	// 					PSAFS.component.Button.createButtonNew({
	// 						text: PSAFS.i18n.text.component.protocol.profitability.ProfitabilityStudy.button.NEW_CONTRIB_STUDY,
	// 						action: PSAFS.modelGen.protocol.profitability.ProfitabilityStudyDataOTOModel.metadata.profitabilityStudyCreationPermissionLevel.name,
	// 						hidden: true,
	// 						handler: function (button) {
	// 							/** @type {PSAFS.component.protocol.profitability.ProfitabilityStudy} */
	// 							const component = button.up('psafsProfitabilityStudy'),
	// 								view = component.lookupController().getView();
	// 							view.setLoading(true);
	// 							const params = {
	// 								protocolId: component.getProtocolId(),
	// 								protocolRequestId: component.getProtocolRequestId()
	// 							};
	// 							BC.utils.RequestUtils
	// 								.ajax({
	// 									url: 'profitabilityStudy/createProfitabilityStudy.json',
	// 									params: BC.utils.RequestUtils.encodeRequestParams(params),
	// 									tContext: view.lookupController().getViewModel().get('tContext'),
	// 								})
	// 								.then(function (result) {
	// 									if (result.success && result.data) {
	// 										window.open(result.data.url, 'newExternalProfitabilityStudy');
	// 										component.lookupController().onRefresh();
	// 									}
	// 								}).always(view.setLoading.bind(view, false))
	// 								.done();
	// 						}
	// 					})
	// 				]
	//
	// 			},
	// 			{
	// 				xtype: 'container',
	// 				ident: 'left',
	// 				layout: {
	// 					type: 'vbox'
	// 				},
	// 				width: 500,
	// 				defaults: {
	// 					labelWidth: 200,
	// 					width: 300
	// 				},
	// 				items: [
	// 					{
	// 						xtype: 'bcDisplayField',
	// 						fieldLabel: PSAFS.i18n.text.component.protocol.profitability.ProfitabilityStudy.field.ANNUALPOTENTIALCARCOUNT,
	// 						metadata: PSAFS.modelGen.protocol.profitability.ProfitabilityStudyInfoOTOModel.metadata.annualPotentialCarCount
	// 					},
	// 					{
	// 						xtype: 'bcDisplayField',
	// 						fieldLabel: PSAFS.i18n.text.component.protocol.profitability.ProfitabilityStudy.field.ESTIMATEDRBCVPERCENTAGE,
	// 						metadata: PSAFS.modelGen.protocol.profitability.ProfitabilityStudyInfoOTOModel.metadata.estimatedRbcvPercentage,
	// 						format: '#.# %'
	// 					},
	// 					{
	// 						xtype: 'bcDisplayField',
	// 						fieldLabel: PSAFS.i18n.text.component.protocol.profitability.ProfitabilityStudy.field.ESTIMATEDRBCVPERCAR,
	// 						metadata: PSAFS.modelGen.protocol.profitability.ProfitabilityStudyInfoOTOModel.metadata.estimatedRbcvPerCar
	// 					},
	// 					{
	// 						xtype: 'bcDisplayField',
	// 						fieldLabel: PSAFS.i18n.text.component.protocol.profitability.ProfitabilityStudy.field.EXCHANGECURRENCY,
	// 						metadata: PSAFS.modelGen.protocol.profitability.ProfitabilityStudyInfoOTOModel.metadata.exchangeCurrency
	// 					},
	// 					{
	// 						xtype: 'bcDisplayField',
	// 						fieldLabel: PSAFS.i18n.text.component.protocol.profitability.ProfitabilityStudy.field.PROFITABILITYDATE,
	// 						metadata: PSAFS.modelGen.protocol.profitability.ProfitabilityStudyInfoOTOModel.metadata.profitabilityDate
	// 					},
	// 					{
	// 						xtype: 'bcDisplayField',
	// 						fieldLabel: PSAFS.i18n.text.component.protocol.profitability.ProfitabilityStudy.field.VALIDSINCE1,
	// 						metadata: PSAFS.modelGen.protocol.profitability.ProfitabilityStudyInfoOTOModel.metadata.validSince
	// 					},
	// 					{
	// 						xtype: 'bcDisplayField',
	// 						fieldLabel: PSAFS.i18n.text.component.protocol.profitability.ProfitabilityStudy.field.VALIDSINCE,
	// 						metadata: PSAFS.modelGen.protocol.profitability.ProfitabilityStudyInfoOTOModel.metadata.validUntil
	// 					},
	// 					{
	// 						xtype: 'container',
	// 						layout: {
	// 							type: 'hbox'
	// 						},
	// 						width: 500,
	// 						items: [
	// 							{
	// 								xtype: 'bcDisplayField',
	// 								fieldLabel: PSAFS.i18n.text.component.protocol.profitability.ProfitabilityStudy.field.PROTOCOLPROFITABILITYSTUDYSTATE,
	// 								metadata: PSAFS.modelGen.protocol.profitability.ProfitabilityStudyDataOTOModel.metadata.protocolProfitabilityStudyState,
	// 								labelWidth: 200,
	// 								width: 300,
	// 								renderer: value => {
	// 									if (Ext.isObject(value)) {
	// 										let bgColor = 'transparent';
	// 										switch (value.id) {
	// 											case PSAFS.EnumMetadata.protocol.ProtocolProfitabilityStudyState.constants.IN_PROCESS.name:
	// 												bgColor = 'yellow'
	// 												break;
	// 											case PSAFS.EnumMetadata.protocol.ProtocolProfitabilityStudyState.constants.NOT_STARTED.name:
	// 												bgColor = 'red'
	// 												break;
	// 											case PSAFS.EnumMetadata.protocol.ProtocolProfitabilityStudyState.constants.VALIDATED.name:
	// 												bgColor = 'green'
	// 												break;
	// 											case PSAFS.EnumMetadata.protocol.ProtocolProfitabilityStudyState.constants.ERROR.name:
	// 												bgColor = 'red'
	// 												break;
	// 										}
	// 										return '<div style="background-color: ' + bgColor + '">&nbsp;' + value.text + '&nbsp;</div>'
	// 									}
	//
	// 									return '';
	// 								}
	// 							}, PSAFS.component.Button.createButtonDetail({
	// 								text: PSAFS.i18n.text.component.protocol.profitability.problemsButton.TEXT,
	// 								action: PSAFS.modelGen.protocol.profitability.ProfitabilityStudyDataOTOModel.metadata.profitabilityStudyMessageListViewingPermissionLevel.name,
	// 								hidden: true,
	// 								margin: '0 0 0 30',
	// 								handler: function (button) {
	// 									/** @type {PSAFS.component.protocol.profitability.ProfitabilityStudy} */
	// 									const component = button.up('psafsProfitabilityStudy'),
	// 										view = component.lookupController().getView(),
	// 										vm = component.lookupController().getViewModel(),
	// 										/** @type {PSAFS.protocol.profitability.ProfitabilityStudyDataOTO} */
	// 										studyData = component.getProfitabilityStudyData();
	//
	// 									view.setLoading(true);
	// 									const params = {
	// 										profitabilityStudyId: studyData.currentProfitabilityStudy.profitabilityStudyId
	// 									};
	//
	// 									BC.utils.RequestUtils
	// 										.ajax({
	// 											url: 'profitabilityStudy/readProfitabilityStudyMessageList.json',
	// 											params: BC.utils.RequestUtils.encodeRequestParams(params),
	// 											tContext: view.lookupController().getViewModel().get('tContext'),
	// 										})
	// 										.then(function (result) {
	// 											if (result.success && result.data) {
	// 												vm.set('messageList', result.data);
	// 												view.mask();
	// 												component.getMessageListDialog().show();
	// 											}
	// 										}).always(view.setLoading.bind(view, false))
	// 										.done();
	// 								}
	// 							})
	// 						]
	// 					},
	// 					{
	// 						html: '<b>' + PSAFS.i18n.text.component.protocol.profitability.ProfitabilityStudy.BONUS_INFORMATION_TEXT + '</b>',
	// 					},
	// 					{
	// 						xtype: 'bcCheckBox',
	// 						fieldLabel: PSAFS.i18n.text.component.protocol.profitability.ProfitabilityStudy.field.VOLUMEBONUSCONSIDERED,
	// 						metadata: PSAFS.modelGen.protocol.profitability.ProfitabilityStudyInfoOTOModel.metadata.volumeBonusConsidered,
	// 						readOnly: true,
	// 						labelWidth: 260
	// 					},
	// 					{
	// 						xtype: 'bcCheckBox',
	// 						fieldLabel: PSAFS.i18n.text.component.protocol.profitability.ProfitabilityStudy.field.SPECIALBONUSCONSIDERED,
	// 						metadata: PSAFS.modelGen.protocol.profitability.ProfitabilityStudyInfoOTOModel.metadata.rangeBonusConsidered,
	// 						readOnly: true,
	// 						labelWidth: 260
	// 					},
	// 					{
	// 						xtype: 'bcCheckBox',
	// 						fieldLabel: PSAFS.i18n.text.component.protocol.profitability.ProfitabilityStudy.field.SPECIALBONUSCONSIDERED1,
	// 						metadata: PSAFS.modelGen.protocol.profitability.ProfitabilityStudyInfoOTOModel.metadata.specialBonusConsidered,
	// 						readOnly: true,
	// 						labelWidth: 260
	// 					}
	//
	// 				]
	//
	// 			},
	// 		]
	// 	},
	// 	{
	// 		xtype: 'container',
	// 		layout: {
	// 			type: 'vbox',
	// 			align: 'stretch'
	// 		},
	// 		//scrollable: true,
	// 		flex: 1,
	// 		//minWidth: 1000,
	// 		items: [
	// 			{
	// 				xtype: 'container',
	// 				layout: {
	// 					type: 'hbox'
	// 				},
	// 				margin: '0 0 8 0',
	// 				items: [
	//
	// 					PSAFS.component.Button.createButtonNew({
	// 						text: PSAFS.i18n.text.component.protocol.profitability.ProfitabilityStudy.button.RESTART_STUDY_TIMER,
	// 						action: PSAFS.modelGen.protocol.profitability.ProfitabilityStudyDataOTOModel.metadata.profitabilityStudyDataUpdateSchedulingPermissionLevel.name,
	// 						hidden: true,
	// 						margin: '0 30 0 0',
	// 						handler: function (button) {
	// 							/** @type {PSAFS.component.protocol.profitability.ProfitabilityStudy} */
	// 							const component = button.up('psafsProfitabilityStudy'),
	// 								view = component.lookupController().getView();
	//
	// 							view.setLoading(true);
	// 							/** @type {PSAFS.protocol.profitability.ProfitabilityStudyDataOTO} */
	// 							const profitabilityStudyData = component.getProfitabilityStudyData();
	// 							const params = {
	// 								profitabilityStudyId: profitabilityStudyData.currentProfitabilityStudy.profitabilityStudyId,
	// 								changeTimestamp: profitabilityStudyData.currentProfitabilityStudy.changeTimestamp
	// 							};
	// 							BC.utils.RequestUtils
	// 								.ajax({
	// 									url: 'profitabilityStudy/scheduleProfitabilityStudyDataUpdate.json',
	// 									params: BC.utils.RequestUtils.encodeRequestParams(params),
	// 									tContext: view.lookupController().getViewModel().get('tContext'),
	// 								})
	// 								.then(function (result) {
	// 									if (result.success) {
	// 										view.doFireEvent('refresh');
	// 									}
	// 								}).always(view.setLoading.bind(view, false))
	// 								.done();
	// 						}
	// 					}),
	// 					{
	// 						xtype: 'bcDisplayField',
	// 						fieldLabel: PSAFS.i18n.text.component.protocol.profitability.ProfitabilityStudy.field.PROTOCOLSTUDYEXPIREDAT,
	// 						metadata: PSAFS.modelGen.protocol.profitability.ProfitabilityStudyDataOTOModel.metadata.protocolStudyExpiredAt,
	// 						format: BC.utils.DateUtils.formats.DATE_TIME_WITHOUT_SECONDS,
	// 						labelWidth: 150,
	// 						width: 280,
	// 						hidden: true
	// 					}
	// 				]
	// 			},
	// 			{
	// 				html: PSAFS.i18n.text.component.protocol.profitability.ProfitabilityStudy.grid.title.HISTORY_OF_CONTRIB_STUDIES
	// 			},
	// 			{
	// 				xtype: 'bcGridPanel',
	// 				gridConfig: null,
	// 				height: 270,
	// 				width: 960,
	// 				scrollable: true,
	// 				border: true,
	// 				store: {
	// 					type: 'bcGridStore',
	// 					model: 'PSAFS.modelGen.protocol.profitability.ProfitabilityStudyItemOTOModel',
	// 					proxy: {
	// 						type: 'memory'
	// 					}
	// 				},
	// 				columns: function () {
	// 					const m = PSAFS.modelGen.protocol.profitability.ProfitabilityStudyItemOTOModel.metadata,
	// 						getCol = BC.utils.ClassicGridUtils.getColumnByType;
	//
	// 					return [
	// 						getCol({
	// 							text: PSAFS.i18n.text.component.protocol.profitability.ProfitabilityStudy.grid.column.VALIDSINCE,
	// 							metadata: m.validSince,
	// 							cellTooltip: true,
	// 							width: 90
	// 						}),
	// 						getCol({
	// 							text: PSAFS.i18n.text.component.protocol.profitability.ProfitabilityStudy.grid.column.VALIDUNTIL,
	// 							metadata: m.validUntil,
	// 							cellTooltip: true,
	// 							width: 90
	// 						}),
	// 						getCol({
	// 							text: PSAFS.i18n.text.component.protocol.profitability.ProfitabilityStudy.grid.column.STATE,
	// 							metadata: m.state,
	// 							cellTooltip: true,
	// 							width: 100
	// 						}),
	// 						getCol({
	// 							text: PSAFS.i18n.text.component.protocol.profitability.ProfitabilityStudy.grid.column.PROFITABILITYSTUDYCODE,
	// 							metadata: m.profitabilityStudyCode,
	// 							cellTooltip: true,
	// 							width: 100
	// 						}),
	// 						getCol({
	// 							text: PSAFS.i18n.text.component.protocol.profitability.ProfitabilityStudy.grid.column.CREATEDBYUSERNAME,
	// 							metadata: m.createdByUserName,
	// 							cellTooltip: true,
	// 							width: 100
	// 						}),
	// 						getCol({
	// 							text: PSAFS.i18n.text.component.protocol.profitability.ProfitabilityStudy.grid.column.ANNUALPOTENTIALCARCOUNT,
	// 							metadata: m.annualPotentialCarCount,
	// 							cellTooltip: true,
	// 							width: 70
	// 						}),
	// 						getCol({
	// 							text: PSAFS.i18n.text.component.protocol.profitability.ProfitabilityStudy.grid.column.PROFITABILITYDATE1,
	// 							metadata: m.estimatedRbcvPercentage,
	// 							cellTooltip: true,
	// 							width: 70
	// 						}),
	// 						getCol({
	// 							text: PSAFS.i18n.text.component.protocol.profitability.ProfitabilityStudy.grid.column.ESTIMATEDRBCVPERCAR,
	// 							metadata: m.estimatedRbcvPerCar,
	// 							cellTooltip: true,
	// 							width: 100
	// 						}),
	// 						getCol({
	// 							text: PSAFS.i18n.text.component.protocol.profitability.ProfitabilityStudy.grid.column.EXCHANGECURRENCY,
	// 							metadata: m.exchangeCurrency,
	// 							cellTooltip: true,
	// 							width: 80
	// 						}),
	// 						getCol({
	// 							text: PSAFS.i18n.text.component.protocol.profitability.ProfitabilityStudy.grid.column.CARMODELCOUNT,
	// 							metadata: m.carModelCount,
	// 							cellTooltip: true,
	// 							width: 80
	// 						}),
	// 						getCol({
	// 							text: PSAFS.i18n.text.component.protocol.profitability.ProfitabilityStudy.grid.column.VOLUMEBONUSCONSIDERED,
	// 							metadata: m.volumeBonusConsidered,
	// 							cellTooltip: true,
	// 							width: 80
	// 						}),
	// 						getCol({
	// 							text: PSAFS.i18n.text.component.protocol.profitability.ProfitabilityStudy.grid.column.RANGEBONUSCONSIDERED,
	// 							metadata: m.rangeBonusConsidered,
	// 							cellTooltip: true,
	// 							width: 80
	// 						})
	// 					];
	// 				}
	// 			}
	// 		]
	// 	},
	//
	// 	{
	// 		xtype: 'container',
	// 		//flex: 1,
	// 		width: 100,
	// 		layout: {
	// 			type: 'vbox',
	// 			align: 'bottom',
	// 			pack: 'end'
	// 		},
	// 		items: [
	// 			PSAFS.component.Button.createButtonDown({
	// 				text: PSAFS.i18n.text.component.protocol.profitability.ProfitabilityStudy.button.SHOW,
	// 				action: 'show',
	// 				hidden: true,
	// 				handler: function (button) {
	// 					button.up('psafsProfitabilityStudy').setMinimalized(false);
	// 				}
	//
	// 			}),
	// 			PSAFS.component.Button.createButtonUp({
	// 				text: PSAFS.i18n.text.component.protocol.profitability.ProfitabilityStudy.button.HIDE,
	// 				action: 'hide',
	//
	// 				handler: function (button) {
	// 					button.up('psafsProfitabilityStudy').setMinimalized(true);
	// 				}
	// 			}),
	// 		]
	// 	},
	//
	//
	// ],
	//
	// /**
	//  * @param {PSAFS.protocol.profitability.ProfitabilityStudyDataOTO} data
	//  */
	// updateProfitabilityStudyData: function (data) {
	// 	this.setPermissionLevel(data.viewProfitabilityStudyDataPermissionLevel);
	//
	// 	const m = PSAFS.modelGen.protocol.profitability.ProfitabilityStudyInfoOTOModel.metadata;
	// 	let formField = null;
	// 	if (data.currentProfitabilityStudy === null) {
	// 		data.currentProfitabilityStudy = BC.utils.RecordUtils.createNullTOByMetadata(PSAFS.modelGen.protocol.profitability.ProfitabilityStudyInfoOTOModel.metadata);
	// 		this.setMinimalized(true);
	// 	} else {
	// 		this.setMinimalized(false);
	// 	}
	// 	for (let item in data.currentProfitabilityStudy) {
	// 		formField = this.down('[name=' + item + ']');
	// 		if (formField) {
	// 			if (item === m.estimatedRbcvPerCar.name) {
	// 				if (data.currentProfitabilityStudy[item]) {
	// 					formField.setValue(data.currentProfitabilityStudy[item] + ' ' + data.currentProfitabilityStudy[m.currency.name]);
	// 				} else {
	// 					formField.setValue(data.currentProfitabilityStudy[item]);
	// 				}
	// 			} else {
	// 				formField.setValue(data.currentProfitabilityStudy[item]);
	// 			}
	// 		}
	// 	}
	// 	formField = this.down('[name=' + PSAFS.modelGen.protocol.profitability.ProfitabilityStudyDataOTOModel.metadata.protocolProfitabilityStudyState.name + ']');
	// 	formField.setValue(data.protocolProfitabilityStudyState);
	//
	// 	formField = this.down('[name=' + PSAFS.modelGen.protocol.profitability.ProfitabilityStudyDataOTOModel.metadata.protocolStudyExpiredAt.name + ']');
	// 	formField.setValue(data.protocolStudyExpiredAt);
	// 	formField.setHidden(!data.protocolStudyExpiredAt);
	//
	// 	let button = this.down('[action=' + PSAFS.modelGen.protocol.profitability.ProfitabilityStudyDataOTOModel.metadata.profitabilityStudyCreationPermissionLevel.name + ']');
	// 	button.setPermissionLevel(data.profitabilityStudyCreationPermissionLevel);
	//
	// 	button = this.down('[action=' + PSAFS.modelGen.protocol.profitability.ProfitabilityStudyDataOTOModel.metadata.profitabilityStudyDataUpdateSchedulingPermissionLevel.name + ']');
	// 	button.setPermissionLevel(data.profitabilityStudyDataUpdateSchedulingPermissionLevel);
	//
	// 	button = this.down('[action=' + PSAFS.modelGen.protocol.profitability.ProfitabilityStudyDataOTOModel.metadata.profitabilityStudyMessageListViewingPermissionLevel.name + ']');
	// 	button.setPermissionLevel(data.profitabilityStudyMessageListViewingPermissionLevel);
	//
	// 	this.down('grid').getStore().loadRawData(data.profitabilityStudyList);
	// },
	//
	// /**
	//  *
	//  * @param {boolean} newValue
	//  */
	// updateMinimalized: function (newValue) {
	// 	if (!this.rendered) {
	// 		return;
	// 	}
	// 	this.down('[action=show]').setHidden(!newValue);
	// 	this.down('[action=hide]').setHidden(newValue);
	// 	//const fieldset = button.up('fieldset');
	// 	this.down('[ident=left]').setHidden(newValue);
	// 	this.down('grid').setHidden(newValue);
	// }

// VERSION 1 - End. -----------------------------------------------------------------------------------------------------------------------

// VERSION 2 - Start ----------------------------------------------------------------------------------------------------------------------
	requires: [
		'BC.component.form.DisplayField',
		'BC.component.grid.GridPanel',
		'BC.data.GridStore',
		'BC.utils.ClassicGridUtils',
		'BC.utils.MessageUtils',
		'BC.utils.NumberUtils',
		'Ext.container.Container',
		'Ext.data.proxy.Memory',
		'Ext.layout.container.Absolute',
		'Ext.layout.container.Fit',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'Ext.util.Format',
		'PSAFS.component.Button',
		'PSAFS.component.DynamicLight',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.profitability.ProfitabilityStudyDataOTOModel',
		'PSAFS.modelGen.protocol.profitability.ProfitabilityStudyInfoOTOModel',
		'PSAFS.modelGen.protocol.profitability.ProfitabilityStudyItemOTOModel',
		'PSAFS.view.finance.approval.detail.FinancialApprovalDetail'
	],

	uses: [
		'BC.component.DialogWindow',
		'BC.utils.BehaviorUtils',
		'BC.utils.LinkUtils',
		'BC.utils.RecordUtils',
		'BC.utils.ResourceUtils',
		'PSAFS.view.main.MainTabPanel'
	],

	config: {
		/**
		 * @cfg {PSAFS.protocol.profitability.ProfitabilityStudyDataOTO}
		 */
		profitabilityStudyData: null,

		protocolId: null,

		protocolRequestId: null,

		changeTimestamp: null,

		minimalized: null,

		disableCollapse: false
	},

	title: PSAFS.i18n.text.component.protocol.profitability.ProfitabilityStudy.TITLE,

	layout: {
		type: 'hbox'
	},
	minHeight: 30,
	//minWidth: 1690,

	hidden: true,

	lazyItems: [
		{
			xtype: 'bcDialogWindow',
			lazyConfigName: 'messageListDialog',
			title: PSAFS.i18n.text.component.protocol.profitability.problemsDialog.TITLE,
			layout: 'fit',
			closeAction: 'hide',
			scrollable: 'y',
			resizable: false,
			closable: false,
			height: 320,
			width: 600,
			bbar: [
				'->',
				PSAFS.component.Button.createButtonClose({
					modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll,
					handler: function (button) {
						const component = button.up('psafsProfitabilityStudy'),
							view = component.lookupController().getView();

						component.getMessageListDialog().hide();
						view.unmask();
					}
				})
			],
			items: [
				{
					xtype: 'component',
					bind: {
						data: '{messageList}'
					},
					tpl: new Ext.XTemplate(
						'<tpl for=".">',
						'	<div style="padding: 10px; width: 580px">',
						'		<div style="width: 100%"><span>{[values.messageType.text]}: </span>{[values.messageCode]}</div>',
						'		<div style="border-top: 1px solid #bbb; padding: 2px; width: 100%">{[values.text]}</div>',
						'	</div>',
						'</tpl>'
					)
				}
			]
		}
	],

	items: [
		{
			xtype: 'container',
			layout: {
				type: 'vbox',
				align: 'stretch'
			},
			width: 400,
			defaults: {
				labelWidth: 200
			},
			items: [
				{
					xtype: 'bcDisplayField',
					fieldLabel: PSAFS.i18n.text.component.protocol.profitability.ProfitabilityStudy.PROFITABILITYSTUDYCODE,
					metadata: PSAFS.modelGen.protocol.profitability.ProfitabilityStudyInfoOTOModel.metadata.profitabilityStudyCode,
					labelStyle: 'font-weight: bold;',
					width: 400,
					labelWidth: 200,
					renderer: function (value) {
						/** @type {PSAFS.protocol.profitability.ProfitabilityStudyDataOTO} */
						let profitabilityStudyData = this.up('psafsProfitabilityStudy').getProfitabilityStudyData();

						return (profitabilityStudyData && BC.utils.BehaviorUtils.isEnabled(profitabilityStudyData.externalProfitabilityStudyViewingPermissionLevel))
							? BC.utils.LinkUtils.generateLink(value, function () {
								window.open(profitabilityStudyData.currentProfitabilityStudy.externalProfitabilityStudyUrl, 'externalProfitabilityStudy');
							})
							: value;
					},
				},
				{
					xtype: 'container',
					hideIfMinimized: true,
					layout: {
						type: 'vbox',
						align: 'stretch'
					},
					width: 400,
					defaults: {
						labelWidth: 200
					},
					items: [
						{
							xtype: 'bcDisplayField',
							fieldLabel: PSAFS.i18n.text.component.protocol.profitability.ProfitabilityStudy.field.ANNUALPOTENTIALCARCOUNT,
							metadata: PSAFS.modelGen.protocol.profitability.ProfitabilityStudyInfoOTOModel.metadata.annualPotentialCarCount

						},
						{
							xtype: 'bcDisplayField',
							//fieldLabel: PSAFS.i18n.text.component.protocol.profitability.ProfitabilityStudy.field.ESTIMATEDRBCVPERCENTAGE,
							fieldLabel: PSAFS.i18n.text.component.protocol.profitability.ProfitabilityStudy.field.ESTIMATEDRBCVPERCENTAGE_DEAL,
							metadata: PSAFS.modelGen.protocol.profitability.ProfitabilityStudyInfoOTOModel.metadata.estimatedRbcvPercentage,
							format: BC.utils.NumberUtils.formats.DECIMAL_PERCENT
						},
						{
							xtype: 'bcDisplayField',
							fieldLabel: PSAFS.i18n.text.component.protocol.profitability.ProfitabilityStudy.field.ESTIMATEDRBCVPERCAR_DEAL,
							metadata: PSAFS.modelGen.protocol.profitability.ProfitabilityStudyInfoOTOModel.metadata.estimatedRbcvPerCar
						},
						{
							xtype: 'bcDisplayField',
							fieldLabel: PSAFS.i18n.text.component.protocol.profitability.ProfitabilityStudy.field.TARGETEDRBCVPERCENTAGE_DEAL,
							metadata: PSAFS.modelGen.protocol.profitability.ProfitabilityStudyInfoOTOModel.metadata.targetedRbcvAmount
						},
						{
							xtype: 'bcDisplayField',
							fieldLabel: PSAFS.i18n.text.component.protocol.profitability.ProfitabilityStudy.field.EXCHANGECURRENCY,
							metadata: PSAFS.modelGen.protocol.profitability.ProfitabilityStudyInfoOTOModel.metadata.exchangeCurrency
						},
						{
							xtype: 'bcDisplayField',
							fieldLabel: PSAFS.i18n.text.component.protocol.profitability.ProfitabilityStudy.field.PROFITABILITYDATE,
							metadata: PSAFS.modelGen.protocol.profitability.ProfitabilityStudyInfoOTOModel.metadata.profitabilityDate
						},
						{
							xtype: 'bcDisplayField',
							fieldLabel: PSAFS.i18n.text.component.protocol.profitability.ProfitabilityStudy.field.VALIDSINCE1,
							metadata: PSAFS.modelGen.protocol.profitability.ProfitabilityStudyInfoOTOModel.metadata.validSince
						},
						{
							xtype: 'bcDisplayField',
							fieldLabel: PSAFS.i18n.text.component.protocol.profitability.ProfitabilityStudy.field.VALIDSINCE,
							metadata: PSAFS.modelGen.protocol.profitability.ProfitabilityStudyInfoOTOModel.metadata.validUntil
						},
						{
							xtype: 'bcDisplayField',
							fieldLabel: PSAFS.i18n.text.component.protocol.profitability.ProfitabilityStudy.field.PROTOCOLPROFITABILITYSTUDYSTATE,
							metadata: PSAFS.modelGen.protocol.profitability.ProfitabilityStudyDataOTOModel.metadata.protocolProfitabilityStudyState,
							labelWidth: 200,
							width: 300,
							renderer: value => {
								if (Ext.isObject(value)) {
									let bgColor = 'transparent';
									switch (value.id) {
										case PSAFS.EnumMetadata.protocol.ProtocolProfitabilityStudyState.constants.IN_PROCESS.name:
											bgColor = 'yellow';
											break;
										case PSAFS.EnumMetadata.protocol.ProtocolProfitabilityStudyState.constants.NOT_STARTED.name:
											bgColor = 'red';
											break;
										case PSAFS.EnumMetadata.protocol.ProtocolProfitabilityStudyState.constants.VALIDATED.name:
											bgColor = 'green';
											break;
										case PSAFS.EnumMetadata.protocol.ProtocolProfitabilityStudyState.constants.ERROR.name:
											bgColor = 'red';
											break;
									}
									return '<div style="background-color: ' + bgColor + '">&nbsp;' + value.text + '&nbsp;</div>'
								}

								return '';
							}
						},
						{
							xtype: 'container',
							layout: {
								type: 'hbox'
							},
							margin: '6 0 0 0',
							items: [
								PSAFS.component.Button.createButtonNew({
									text: PSAFS.i18n.text.component.protocol.profitability.financialApprovalCreationButton.TEXT,
									action: PSAFS.modelGen.protocol.profitability.ProfitabilityStudyDataOTOModel.metadata.financialApprovalCreationPermissionLevel.name,
									hidden: true,
									width: 190,
									handler: function (button) {
										const component = button.up('psafsProfitabilityStudy');
										/** @type {PSAFS.protocol.profitability.ProfitabilityStudyDataOTO} */
										const studyData = component.getProfitabilityStudyData();
										PSAFS.view.main.MainTabPanel.openTab({
											xtype: 'psafsFinancialApprovalDetail',
											viewModel: {
												data: {
													profitabilityStudyId: studyData.currentProfitabilityStudy.profitabilityStudyId,
													protocolId: component.getProtocolId(),
													protocolRequestId: component.getProtocolRequestId(),
													tabMode: BC.utils.BehaviorUtils.modes.create,
												}
											},
											listeners: {
												datachanged: function (button) {
													// /** @type {PSAFS.component.protocol.profitability.ProfitabilityStudy} */
													// const component = button.up('psafsProfitabilityStudy');
													component.doFireEvent('datachanged');
													// const view = component.lookupController().getView() ;
												}
											}
										});
									}
								}),
								PSAFS.component.Button.createButtonDetail({
									text: PSAFS.i18n.text.component.protocol.profitability.financialApprovalCreationButton.TEXT,
									action: PSAFS.modelGen.protocol.profitability.ProfitabilityStudyDataOTOModel.metadata.financialApprovalViewingPermissionLevel.name,
									hidden: true,
									width: 190,
									handler: function (button) {
										const component = button.up('psafsProfitabilityStudy');
										/** @type {PSAFS.protocol.profitability.ProfitabilityStudyDataOTO} */
										const studyData = component.getProfitabilityStudyData();
										PSAFS.view.main.MainTabPanel.openTab({
											xtype: 'psafsFinancialApprovalDetail',
											viewModel: {
												data: {
													financialApprovalId: studyData.financialApprovalId,
													tabMode: BC.utils.BehaviorUtils.modes.view,
												}
											},
											listeners: {
												datachanged: function (button) {
													// /** @type {PSAFS.component.protocol.profitability.ProfitabilityStudy} */
													// const component = button.up('psafsProfitabilityStudy');
													component.doFireEvent('datachanged');
													// const view = component.lookupController().getView() ;
												}
											}
										});
									}
								}),
								{
									xtype: 'psafsDynamicLight',
									defaultBindProperty: null,
									margin: '0 5 0 12'
								},
								{
									xtype: 'bcDisplayField',
									metadata: PSAFS.modelGen.protocol.profitability.ProfitabilityStudyDataOTOModel.metadata.protocolFinancialApprovalState,
									value: 'PDA'
								}
							]
						},

						PSAFS.component.Button.createButtonDetail({
							text: PSAFS.i18n.text.component.protocol.profitability.problemsButton.TEXT,
							action: PSAFS.modelGen.protocol.profitability.ProfitabilityStudyDataOTOModel.metadata.profitabilityStudyMessageListViewingPermissionLevel.name,
							hidden: true,
							margin: '6 0 0 80',
							handler: function (button) {
								/** @type {PSAFS.component.protocol.profitability.ProfitabilityStudy} */
								const component = button.up('psafsProfitabilityStudy');
								const view = component.lookupController().getView(),
									vm = component.lookupController().getViewModel();
								/** @type {PSAFS.protocol.profitability.ProfitabilityStudyDataOTO} */
								const studyData = component.getProfitabilityStudyData();

								view.setLoading(true);
								const params = {
									profitabilityStudyId: studyData.currentProfitabilityStudy.profitabilityStudyId
								};

								BC.utils.RequestUtils
									.ajax({
										url: 'profitabilityStudy/readProfitabilityStudyMessageList.json',
										params: BC.utils.RequestUtils.encodeRequestParams(params),
										tContext: view.lookupController().getViewModel().get('tContext'),
									})
									.then(function (result) {
										if (result.success && result.data) {
											vm.set('messageList', result.data);
											view.mask();
											component.getMessageListDialog().show();
										}
									}).always(view.setLoading.bind(view, false))
									.done();
							}
						})
					]
				}
			]
		},
		{
			xtype: 'container',
			layout: {
				type: 'vbox',
				align: 'stretch'
			},
			width: 400,
			margin: '0 30',
			defaults: {
				labelWidth: 200
			},
			items: [
				{
					xtype: 'container',
					layout: {
						type: 'absolute',
					},
					width: 400,
					height: 34,
					items: [
						PSAFS.component.Button.createButtonNew({
							text: PSAFS.i18n.text.protocol.profitability.ProfitabilityStudy.button.MANUAL_STUDY,
							action: PSAFS.modelGen.protocol.profitability.ProfitabilityStudyDataOTOModel.metadata.profitabilityStudyManualCreationPermissionLevel.name,
							hidden: true,
							handler: function (button) {
								const component = button.up('psafsProfitabilityStudy');
								component.createManualProfitabilityStudy(button, false);
							},
							x: 0,
							y: 0
						}),
						PSAFS.component.Button.createButtonNew({
							text: PSAFS.i18n.text.protocol.profitability.ProfitabilityStudy.button.AUTO_STUDY,
							action: PSAFS.modelGen.protocol.profitability.ProfitabilityStudyDataOTOModel.metadata.profitabilityStudyAutomaticCreationPermissionLevel.name,
							hidden: true,
							handler: function (button) {
								const component = button.up('psafsProfitabilityStudy');
								component.createAutomaticProfitabilityStudy(button, false);
							},
							x: 200,
							y: 0
						})
					]
				},

				{
					xtype: 'bcDisplayField',
					fieldLabel: PSAFS.i18n.text.component.protocol.profitability.ProfitabilityStudy.field.FINANCINGTYPE,
					metadata: PSAFS.modelGen.protocol.profitability.ProfitabilityStudyInfoOTOModel.metadata.financingType,
					margin: '12 0 0 0',
					hideIfMinimized: true
				},
				{
					xtype: 'bcDisplayField',
					fieldLabel: PSAFS.i18n.text.component.protocol.profitability.ProfitabilityStudy.field.PROTOCOLBUYBACKTYPE,
					metadata: PSAFS.modelGen.protocol.profitability.ProfitabilityStudyInfoOTOModel.metadata.protocolBuybackType,
					hideIfMinimized: true
				},
				{
					xtype: 'bcDisplayField',
					fieldLabel: PSAFS.i18n.text.component.protocol.profitability.ProfitabilityStudy.field.BUYBACKPROVISIONAMOUNT,
					metadata: PSAFS.modelGen.protocol.profitability.ProfitabilityStudyInfoOTOModel.metadata.buybackProvisionAmount,
					hideIfMinimized: true
				},
				{
					xtype: 'bcDisplayField',
					fieldLabel: PSAFS.i18n.text.component.protocol.profitability.ProfitabilityStudy.field.BUYBACKPROVISIONPERCENTAGE,
					metadata: PSAFS.modelGen.protocol.profitability.ProfitabilityStudyInfoOTOModel.metadata.buybackProvisionPercentage,
					hideIfMinimized: true
				},
				PSAFS.component.Button.createButton({
					text: PSAFS.i18n.text.protocol.profitability.ProfitabilityStudy.button.DOWLOAD_DEAL_SHEET,
					tooltip: PSAFS.i18n.text.protocol.profitability.ProfitabilityStudy.button.DOWLOAD_DEAL_SHEET.TOOLTIP,
					action: 'downloadDealSheet',
					iconCls: 'fa fa-file-excel',
					hidden: true,
					width: 200,
					handler: function (button) {
						BC.utils.ResourceUtils.downloadFile(
							"system/readDocument.downmedia",
							{ "docId": this.up('psafsProfitabilityStudy').getProfitabilityStudyData().currentProfitabilityStudy.dealSheetDocument.id },
							true
						);

					}
				})
			]
		},
		{
			xtype: 'container',
			layout: {
				type: 'vbox',
				align: 'stretch'
			},
			flex: 1,
			items: [
				{
					html: PSAFS.i18n.text.component.protocol.profitability.ProfitabilityStudy.grid.title.HISTORY_OF_CONTRIB_STUDIES,
					hideIfMinimized: true
				},
				{
					xtype: 'bcGridPanel',
					gridConfig: null,
					height: 270,
					width: 960,
					scrollable: true,
					border: true,
					store: {
						type: 'bcGridStore',
						model: 'PSAFS.modelGen.protocol.profitability.ProfitabilityStudyItemOTOModel',
						proxy: {
							type: 'memory'
						}
					},
					columns: function () {
						const m = PSAFS.modelGen.protocol.profitability.ProfitabilityStudyItemOTOModel.metadata,
							getCol = BC.utils.ClassicGridUtils.getColumnByType;

						return [
							getCol({
								text: PSAFS.i18n.text.component.protocol.profitability.ProfitabilityStudy.grid.column.VALIDSINCE,
								metadata: m.validSince,
								cellTooltip: true,
								width: 90
							}),
							getCol({
								text: PSAFS.i18n.text.component.protocol.profitability.ProfitabilityStudy.grid.column.VALIDUNTIL,
								metadata: m.validUntil,
								cellTooltip: true,
								width: 90
							}),
							getCol({
								text: PSAFS.i18n.text.component.protocol.profitability.ProfitabilityStudy.grid.column.STATE,
								metadata: m.state,
								cellTooltip: true,
								width: 100
							}),
							getCol({
								text: PSAFS.i18n.text.component.protocol.profitability.ProfitabilityStudy.grid.column.PROFITABILITYSTUDYCODE,
								metadata: m.profitabilityStudyCode,
								cellTooltip: true,
								width: 100
							}),
							getCol({
								text: PSAFS.i18n.text.component.protocol.profitability.ProfitabilityStudy.grid.column.CREATEDBYUSERNAME,
								metadata: m.createdByUserName,
								cellTooltip: true,
								width: 100
							}),
							getCol({
								text: PSAFS.i18n.text.component.protocol.profitability.ProfitabilityStudy.grid.column.ANNUALPOTENTIALCARCOUNT,
								metadata: m.annualPotentialCarCount,
								cellTooltip: true,
								width: 70
							}),
							getCol({
								text: PSAFS.i18n.text.component.protocol.profitability.ProfitabilityStudy.grid.column.PROFITABILITYDATE1,
								metadata: m.estimatedRbcvPercentage,
								cellTooltip: true,
								width: 70,
								renderer: function (value) {
									return Ext.util.Format.number(value, BC.utils.NumberUtils.formats.DECIMAL_PERCENT);
								}
							}),
							getCol({
								text: PSAFS.i18n.text.component.protocol.profitability.ProfitabilityStudy.grid.column.ESTIMATEDRBCVPERCAR,
								metadata: m.estimatedRbcvPerCar,
								cellTooltip: true,
								width: 100,
								renderer: function (value, a, row) {
									if (!Ext.isEmpty(row.data) && row.data.currencySymbol) {
										return Ext.util.Format.number(value, BC.utils.NumberUtils.formats.DECIMAL + ' ' + row.data.currencySymbol);
									} else {
										return Ext.util.Format.number(value, BC.utils.NumberUtils.formats.DECIMAL);
									}
								}
							}),
							getCol({
								text: PSAFS.i18n.text.component.protocol.profitability.ProfitabilityStudy.grid.column.BUYBACKPROVISIONAMOUNT,
								metadata: m.buybackProvisionAmount,
								cellTooltip: true,
								width: 120
							}),
							getCol({
								text: PSAFS.i18n.text.component.protocol.profitability.ProfitabilityStudy.grid.column.BUYBACKPROVISIONPERCENTAGE,
								metadata: m.buybackProvisionPercentage,
								cellTooltip: true,
								width: 120
							}),
							getCol({
								text: PSAFS.i18n.text.component.protocol.profitability.ProfitabilityStudy.grid.column.EXCHANGECURRENCY,
								metadata: m.exchangeCurrency,
								cellTooltip: true,
								width: 80
							}),
							getCol({
								text: PSAFS.i18n.text.component.protocol.profitability.ProfitabilityStudy.grid.column.CARMODELCOUNT,
								metadata: m.carModelCount,
								cellTooltip: true,
								width: 80
							}),

							getCol({
								text: PSAFS.i18n.text.protocol.profitability.ProfitabilityStudy.grid.column.DEALSHEETDOCUMENT,
								metadata: m.dealSheetDocument,
								align: 'center',
								renderer: function (value) {
									if (Ext.isEmpty(value)) {
										return '';
									} else {
										return BC.utils.LinkUtils.generateLink('<span class="fa fa-file-excel"></span>', function () {
											BC.utils.ResourceUtils.downloadFile("system/readDocument.downmedia", {
												docId: value.id
											}, true);
										}, PSAFS.i18n.text.protocol.profitability.ProfitabilityStudy.grid.column.dealSheetDocument.TOOLTIP, true);
									}
								},

								width: 100
							}),
						];
					}
				}
			]
		},

		{
			xtype: 'container',
			//flex: 1,
			width: 100,
			layout: {
				type: 'vbox',
				align: 'bottom',
				pack: 'end'
			},
			hidden: true,
			reference: 'minimalizeBtnContainer',
			items: [
				PSAFS.component.Button.createButtonDown({
					text: PSAFS.i18n.text.component.protocol.profitability.ProfitabilityStudy.button.SHOW,
					action: 'show',
					hidden: true,
					handler: function (button) {
						button.up('psafsProfitabilityStudy').setMinimalized(false);
					}

				}),
				PSAFS.component.Button.createButtonUp({
					text: PSAFS.i18n.text.component.protocol.profitability.ProfitabilityStudy.button.HIDE,
					action: 'hide',

					handler: function (button) {
						button.up('psafsProfitabilityStudy').setMinimalized(true);
					}
				}),
			]
		},


	],

	/**
	 * @param {PSAFS.protocol.profitability.ProfitabilityStudyDataOTO} data
	 */
	updateProfitabilityStudyData: function (data) {
		this.setPermissionLevel(data.viewProfitabilityStudyDataPermissionLevel);

		const m = PSAFS.modelGen.protocol.profitability.ProfitabilityStudyInfoOTOModel.metadata;
		let formField = null;
		if (this.getDisableCollapse()) {
			this.down('container[reference=minimalizeBtnContainer]').hide();
		} else {
			this.down('container[reference=minimalizeBtnContainer]').show();
		}
		if (data.currentProfitabilityStudy === null) {
			data.currentProfitabilityStudy = BC.utils.RecordUtils.createNullTOByMetadata(PSAFS.modelGen.protocol.profitability.ProfitabilityStudyInfoOTOModel.metadata);
			if (this.getDisableCollapse()) {
				this.setMinimalized(false);
			} else {
				this.setMinimalized(true);
			}
		} else {
			this.setMinimalized(false);
		}
		for (let item in data.currentProfitabilityStudy) {
			formField = this.down('[name=' + item + ']');
			if (formField) {
				if (item === m.estimatedRbcvPerCar.name || item === m.targetedRbcvAmount.name) {
					if (data.currentProfitabilityStudy[item]) {
						formField.setValue(data.currentProfitabilityStudy[item] + ' ' + data.currentProfitabilityStudy[m.currencySymbol.name]);
					} else {
						formField.setValue(data.currentProfitabilityStudy[item]);
					}
				} else {
					formField.setValue(data.currentProfitabilityStudy[item]);
				}
			}
		}
		formField = this.down('[name=' + PSAFS.modelGen.protocol.profitability.ProfitabilityStudyDataOTOModel.metadata.protocolProfitabilityStudyState.name + ']');
		formField.setValue(data.protocolProfitabilityStudyState);

		formField = this.down('[name=' + PSAFS.modelGen.protocol.profitability.ProfitabilityStudyDataOTOModel.metadata.protocolFinancialApprovalState.name + ']');
		formField.setValue(data.protocolFinancialApprovalState);
		formField.setPermissionLevel(data.protocolFinancialApprovalStateFieldViewingPermissionLevel);

		let button;

		button = this.down('[action=' + PSAFS.modelGen.protocol.profitability.ProfitabilityStudyDataOTOModel.metadata.profitabilityStudyMessageListViewingPermissionLevel.name + ']');
		button.setPermissionLevel(data.profitabilityStudyMessageListViewingPermissionLevel);

		button = this.down('[action=' + PSAFS.modelGen.protocol.profitability.ProfitabilityStudyDataOTOModel.metadata.profitabilityStudyManualCreationPermissionLevel.name + ']');
		button.setPermissionLevel(data.profitabilityStudyManualCreationPermissionLevel);

		button = this.down('[action=' + PSAFS.modelGen.protocol.profitability.ProfitabilityStudyDataOTOModel.metadata.profitabilityStudyAutomaticCreationPermissionLevel.name + ']');
		button.setPermissionLevel(data.profitabilityStudyAutomaticCreationPermissionLevel);

		button = this.down('[action=' + PSAFS.modelGen.protocol.profitability.ProfitabilityStudyDataOTOModel.metadata.financialApprovalCreationPermissionLevel.name + ']');
		button.setPermissionLevel(data.financialApprovalCreationPermissionLevel);

		button = this.down('[action=' + PSAFS.modelGen.protocol.profitability.ProfitabilityStudyDataOTOModel.metadata.financialApprovalViewingPermissionLevel.name + ']');
		button.setPermissionLevel(data.financialApprovalViewingPermissionLevel);

		button = this.down('[action=downloadDealSheet]');
		button.setHidden(data.currentProfitabilityStudy == null || data.currentProfitabilityStudy.dealSheetDocument == null);

		let protocolFinancialApprovalStateColor = 'transparent';
		const c = PSAFS.EnumMetadata.protocol.profitability.ProtocolFinancialApprovalState.constants
		switch (BC.utils.RecordUtils.idOf(data.protocolFinancialApprovalState)) {
			case c.APPROVED.name:
				protocolFinancialApprovalStateColor = 'green';
				break;
			case c.REJECTED.name:
				protocolFinancialApprovalStateColor = 'red';
				break;
			case c.IN_PROCESS.name:
				protocolFinancialApprovalStateColor = 'yellow';
				break;

		}

		formField = this.down('psafsDynamicLight');
		formField.setColor(protocolFinancialApprovalStateColor);
		formField.setPermissionLevel(data.protocolFinancialApprovalStateFieldViewingPermissionLevel)


		this.down('grid').getStore().loadRawData(data.profitabilityStudyList);
	},

	/**
	 * @param {Ext.Button} button
	 * @param {Boolean} forceCreation
	 */
	createAutomaticProfitabilityStudy: function (button, forceCreation) {
		/** @type {PSAFS.component.protocol.profitability.ProfitabilityStudy} */
		const me = this,
			component = button.up('psafsProfitabilityStudy'),
			view = component.lookupController().getView();
		const params = {
			protocolId: component.getProtocolId(),
			protocolRequestId: component.getProtocolRequestId(),
			forceCreation: forceCreation
		};
		view.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: 'profitabilityStudy/createAutomaticProfitabilityStudy.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: view.lookupController().getViewModel().get('tContext'),
			})
			.then(function (result) {
				if (result.success && result.data) {
					/** @type {PSAFS.protocol.profitability.ProfitabilityStudyAutomaticCreationResultOTO} */
					const data = result.data;
					if (data.success) {
						if (data.message) {
							BC.utils.MessageUtils.showMsgBox(
								{
									msg: data.message.text,
									type: data.message.messageType.id
								});
						}
						component.lookupController().onRefresh();
					} else if (!Ext.isEmpty(data.message)) {
						if (data.manualCreationRequired) {
							Ext.MessageBox.confirm(data.message.messageType.id, data.message.text, function (btn) {
								if (btn === 'yes') {
									me.createManualProfitabilityStudy(button, forceCreation);
								}
							});
						} else {
							BC.utils.MessageUtils.showMsgBox(
								{
									msg: data.message.text,
									type: data.message.messageType.id
								});
						}
					} else if (!Ext.isEmpty(data.confirmationMessageList)) {
						if (data.forceCreationPossible) {
							me.confirmationAutoMessageList(button, data.confirmationMessageList);
						}
					}
				}
			}).always(view.setLoading.bind(view, false))
			.done();
	},

	/**
	 * @param {Ext.Button} button
	 * @param {Boolean} forceCreation
	 * @param {Boolean} functionFirstCycle
	 */
	createManualProfitabilityStudy: function (button, forceCreation, functionFirstCycle = true) {
		/** @type {PSAFS.component.protocol.profitability.ProfitabilityStudy} */
		const me = this,
			component = button.up('psafsProfitabilityStudy'),
			view = component.lookupController().getView();
		const params = {
			protocolId: component.getProtocolId(),
			protocolRequestId: component.getProtocolRequestId(),
			forceCreation: forceCreation
		};
		if (functionFirstCycle) {
			BC.utils.MessageUtils.showMsgBox({
				type: BC.utils.MessageUtils.types.WARNING,
				msg: PSAFS.i18n.text.protocol.profitability.ProfitabilityStudy.createManualProfitabilityStudy.WARNING
			}, () => {
				me.createManualProfitabilityStudy(button, forceCreation, false)
			});
		} else {
			BC.utils.RequestUtils
				.ajax({
					url: 'profitabilityStudy/createManualProfitabilityStudy.json',
					params: BC.utils.RequestUtils.encodeRequestParams(params),
					tContext: view.lookupController().getViewModel().get('tContext'),
				})
				.then(function (result) {
					if (result.success && result.data) {
						/** @type {PSAFS.protocol.profitability.ProfitabilityStudyManualCreationResultOTO} */
						const data = result.data;
						if (data.success) {
							if (data.message) {
								BC.utils.MessageUtils.showMsgBox(
									{
										msg: data.message.text,
										type: data.message.messageType.id
									});
							}
							if (data.externalProfitabilityStudyUrl) {
								window.open(data.externalProfitabilityStudyUrl, '_blank');
							}
							component.lookupController().onRefresh();
						} else if (!Ext.isEmpty(data.message)) {
							BC.utils.MessageUtils.showMsgBox(
								{
									msg: data.message.text,
									type: data.message.messageType.id
								});
						} else if (!Ext.isEmpty(data.confirmationMessageList)) {
							if (data.forceCreationPossible) {
								me.confirmationManualMessageList(button, data.confirmationMessageList, functionFirstCycle);
							}
						}
					}
				}).always(view.setLoading.bind(view, false))
				.done();
		}
	},

	/**
	 * @param {Ext.Button} button
	 * @param {Object[]} confirmationMessageList {@link MessageOTO[]}
	 * @param {Boolean} functionFirstCycle
	 * @param {number} confirmationMessageListPosition
	 */
	confirmationManualMessageList: function (button, confirmationMessageList, functionFirstCycle, confirmationMessageListPosition = 0) {
		let me = this;
		if (confirmationMessageList.length > confirmationMessageListPosition) {
			let msg = confirmationMessageList[confirmationMessageListPosition];
			Ext.Msg.show({
				title: msg.messageType.text,
				message: msg.text,
				buttons: Ext.Msg.YESNO,
				icon: BC.Msg[msg.messageType.id],
				fn: function (btn) {
					if (btn === 'yes') {
						me.confirmationManualMessageList(button, confirmationMessageList, functionFirstCycle, confirmationMessageListPosition + 1);
					}
				}
			});
		} else {
			me.createManualProfitabilityStudy(button, true, functionFirstCycle);
		}
	},

	/**
	 * @param {Ext.Button} button
	 * @param {Object[]} confirmationMessageList {@link MessageOTO[]}
	 * @param {number} confirmationMessageListPosition
	 */
	confirmationAutoMessageList: function (button, confirmationMessageList, confirmationMessageListPosition = 0) {
		let me = this;
		if (confirmationMessageList.length > confirmationMessageListPosition) {
			let msg = confirmationMessageList[confirmationMessageListPosition];
			Ext.Msg.show({
				title: msg.messageType.text,
				message: msg.text,
				buttons: Ext.Msg.YESNO,
				icon: BC.Msg[msg.messageType.id],
				fn: function (btn) {
					if (btn === 'yes') {
						me.confirmationAutoMessageList(button, confirmationMessageList, confirmationMessageListPosition + 1);
					}
				}
			});
		} else {
			me.createAutomaticProfitabilityStudy(button, true);
		}
	},

	/**
	 *
	 * @param {boolean} newValue
	 */
	updateMinimalized: function (newValue) {
		if (!this.rendered) {
			return;
		}
		Ext.suspendLayouts();
		this.down('[action=show]').setHidden(!newValue);
		this.down('[action=hide]').setHidden(newValue);
		//const fieldset = button.up('fieldset');
		//this.down('[ident=left]').setHidden(newValue);
		this.query('[hideIfMinimized]').forEach(function (field) {
			field.setHidden(newValue);
		})
		Ext.resumeLayouts();
		this.down('grid').setHidden(newValue);

	}

// VERSION 2 - End. -----------------------------------------------------------------------------------------------------------------------

});