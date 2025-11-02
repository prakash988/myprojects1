/**
 * planer detail tab view model
 *
 * @author Ladislav Solana
 * @since 4.2.2019
 * @abstract
 */
Ext.define('HDSM.view.planer.detail.PlanerDetailTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.hdsmPlanerDetailTabViewModel',

	requires: [
		'BC.data.Store',
		'BC.data.LocalGridStore',
		'Ext.data.proxy.Memory',
		'HDSM.i18n',
		'HDSM.modelGen.haendler.HaendlerBasicInfoOTOModel',
		'HDSM.modelGen.planer.detail.PlanerBasicInfoOTOModel',
		'HDSM.modelGen.planer.detail.PlanerDataOTOModel',
		'HDSM.modelGen.planer.detail.PlanerJvzEinstufungHistorieOTOModel',
		'HDSM.utils.SchedulerHelper',
		'BC.EnumMetadata',
		'BC.utils.BehaviorUtils',
	],

	mixins: ['BC.data.mixin.TContextModelMixin'],

	constructor: function (cfg) {
		const me = this;
		me.callParent([cfg]);

		const planerType = me.getView().getPlanerType();
		const urlPrefix = HDSM.utils.SchedulerHelper.getPlanerUrlPrefix(planerType);
		if (urlPrefix) {
			me.set('planerName', urlPrefix);
		}
	},

	stores: {
		jahreStore: {
			type: 'bcStore',
			proxy: 'memory',
		},
		gruppeStore: {
			type: 'bcStore',
			proxy: 'memory',
		},

		historieGridStore: {
			type: 'bcLocalGridStore',
			batchUpdateMode: 'complete',
			model: 'HDSM.modelGen.planer.detail.PlanerJvzEinstufungHistorieOTOModel',
		}
	},

	formulas: {
		ausnahmegenehmigungButtonBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			HDSM.modelGen.planer.detail.PlanerDataOTOModel.metadata.ausnahmegenehmigungCreatePermissionLevel.name,
			'schedulerDataPermissions'
		),

		jvzBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			HDSM.modelGen.haendler.HaendlerBasicInfoOTOModel.metadata.jvzEinstufungModificationPermissionLevel.name
		),
		jvzHistorieBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			HDSM.modelGen.haendler.HaendlerBasicInfoOTOModel.metadata.jvzEinstufungHistoryViewPermissionLevel.name
		),

		isHdlGruppeHidden: {
			bind: '{haendlerHeaderData.' + HDSM.modelGen.haendler.HaendlerBasicInfoOTOModel.metadata.haendlerGrpName.name + '}',
			get: (haendlerGrpName) => {
				return haendlerGrpName === null;
			}
		},
		haendlerHeaderData: {
			bind: '{headerData.' + HDSM.modelGen.planer.detail.PlanerBasicInfoOTOModel.metadata.haendlerBasicInfo.name + '}',
			get: (haendlerHeaderData) => {
				return haendlerHeaderData;
			}
		},
		haendlerInfoSingle: {
			bind: {
				hnummer: '{haendlerHeaderData.' + HDSM.modelGen.haendler.HaendlerBasicInfoOTOModel.metadata.hnummer.name + '}',
				hname: '{haendlerHeaderData.' + HDSM.modelGen.haendler.HaendlerBasicInfoOTOModel.metadata.haendlerName.name + '}',
			},
			get: (data) => {
				return `${data.hnummer} / ${data.hname}`;
			}
		},
		haendlerInfoGruppe: {
			bind: {
				haendlerListe: '{haendlerHeaderData.' + HDSM.modelGen.haendler.HaendlerBasicInfoOTOModel.metadata.haendlerListInGroup.name + '}'
			},
			get: (data) => {
				let text = '';
				data.haendlerListe.forEach(item => {
					text += `${item.nummer} / ${item.name} <br />`
				});
				return text;
			}
		},
		jvzEinstufungValue: {
			bind: {
				planerName: '{planerName}',
				headerData: '{headerData}'
			},
			get: function (data){
				let value = '';
				if (data.planerName === 'lwPlaner') {
					value = data.headerData.haendlerBasicInfo.jvzEinstufungLw;
				} else if (data.planerName === 'vfwPlaner') {
					value = data.headerData.haendlerBasicInfo.jvzEinstufungVfw;
				} else if (data.planerName === 'vbPlaner') {
					value = data.headerData.haendlerBasicInfo.jvzEinstufungVb;
				}
				return value;
			}
		},
		jvzEinstufungLabel: {
			bind: {
				planerName: '{planerName}',
				headerData: '{headerData}'
			},
			get: function (data){
				let label = '';
				if (data.planerName === 'lwPlaner') {
					label = HDSM.i18n.text.JVZ_EINSTUFUNG_LW;
				} else if (data.planerName === 'vfwPlaner') {
					label = HDSM.i18n.text.JVZ_EINSTUFUNG_VFW1;
				} else if (data.planerName === 'vbPlaner') {
					label = HDSM.i18n.text.JVZ_EINSTUFUNG_VB1;
				}
				return label;
			}
		},

		hiddenElektro: {
			bind:  '{haendlerHeaderData.' + HDSM.modelGen.haendler.HaendlerBasicInfoOTOModel.metadata.showElektroVertragSymbol.name + '}',
			get: function (isElektro){
				return isElektro;
			}
		},
		elektroText: {
			bind: '{hiddenElektro}',
			get: function (isElektro){
				return isElektro ? HDSM.i18n.text.ELEKTRO_MIT_TEXT :
					HDSM.i18n.text.ELEKTRO_OHNE_TEXT;
			}
		},
		elektroTooltip: {
			bind: '{hiddenElektro}',
			get: function (isElektro){
				return isElektro ? HDSM.i18n.text.ELEKTRO_MIT_TOOLTIP :
					HDSM.i18n.text.ELEKTRO_OHNE_TOOLTIP;
			}
		},
		hauptPoolingHdlHidden: {
			bind: '{headerData.haendlerBasicInfo}',
			get: function (headerData) {
				return !(headerData.hauptPoolingHaendlerNummer && headerData.hauptPoolingHaendlerName);
			}
		},
		haendlerText: {
			bind: '{haendlerHeaderData}',
			get: function (haendlerHeaderData) {
				return (haendlerHeaderData.hnummer ? haendlerHeaderData.hnummer : '') + '/' + (haendlerHeaderData.haendlerName ? haendlerHeaderData.haendlerName : '')
			}
		},
		haendlerGrpText: {
			bind: '{haendlerHeaderData}',
			get: function (haendlerHeaderData) {
				return (haendlerHeaderData.haendlerGrpNummer ? haendlerHeaderData.haendlerGrpNummer : '') + '/' + (haendlerHeaderData.haendlerGrpName ? haendlerHeaderData.haendlerGrpName : '')
			}
		},
		haendlerPoolingGrpText: {
			bind: '{haendlerHeaderData}',
			get: function (haendlerHeaderData) {
				return (haendlerHeaderData.hauptPoolingHaendlerNummer ? haendlerHeaderData.hauptPoolingHaendlerNummer : '') + '/' + (haendlerHeaderData.hauptPoolingHaendlerName ? haendlerHeaderData.hauptPoolingHaendlerName : '')
			}
		}
	},

	data: {
		idHaendler: undefined,
		jahr: undefined,
		headerData: undefined,
		currentDetailBody: null,
		planerName: null,
		jvzEinstufungModificationPermissionLevel: BC.EnumMetadata.permissionLevel.constants.HIDDEN.name,
		jvzEinstufungHistoryViewPermissionLevel: BC.EnumMetadata.permissionLevel.constants.HIDDEN.name,
		schedulerDataPermissions: null,
		stichtagmessungSupported: false
	}
});
