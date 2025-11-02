/**
 * Vb Monitor detail tab view model
 *
 * @author juraj.mosko
 * @since 02.04.2019
 */
Ext.define('HDSM.view.vbmonitor.detail.VbMonitorDetailTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.hdsmVbMonitorDetailTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.data.Store',
		'BC.data.LocalGridStore',
		'BC.EnumMetadata',
		'BC.utils.BehaviorUtils',
		'Ext.data.proxy.Memory',
		'HDSM.modelGen.haendler.HaendlerBasicInfoOTOModel',
		'HDSM.modelGen.vbmonitor.VbMonitorBasicInfoOTOModel',
		'HDSM.modelGen.vbmonitor.VbMonitorJvzEinstufungHistorieOTOModel'
	],

	stores: {
		jahreStore: {
			type: 'bcStore',
			proxy: 'memory',
		},

		historieGridStore: {
			type: 'bcLocalGridStore',
			batchUpdateMode: 'complete',
			model: 'HDSM.modelGen.vbmonitor.VbMonitorJvzEinstufungHistorieOTOModel'
		}
	},

	formulas: {
		haendlerHeaderData: {
			bind: '{headerData.' + HDSM.modelGen.vbmonitor.VbMonitorBasicInfoOTOModel.metadata.haendlerBasicInfo.name + '}',
			get: (haendlerHeaderData) => {
				return haendlerHeaderData;
			}
		},
		haendlerInfoSingle:
			{
				bind: {
					hnummer: '{haendlerHeaderData.' + HDSM.modelGen.haendler.HaendlerBasicInfoOTOModel.metadata.hnummer.name + '}',
					hname: '{haendlerHeaderData.' + HDSM.modelGen.haendler.HaendlerBasicInfoOTOModel.metadata.haendlerName.name + '}',
				}
				,
				get: (data) => {
					return `${data.hnummer} / ${data.hname}`;
				}
			}
		,
		haendlerInfoGruppe: {
			bind: {
				haendlerListe: '{haendlerHeaderData.' + HDSM.modelGen.haendler.HaendlerBasicInfoOTOModel.metadata.haendlerListInGroup.name + '}'
			}
			,
			get: (data) => {
				let text = '';
				data.haendlerListe.forEach(item => {
					text += `${item.nummer} / ${item.name} <br />`
				});
				return text;
			}
		},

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
		}
	},

	data: {
		idHaendler: undefined,
		jahr: undefined,
		headerData: undefined,
		currentDetailBody: null,
		jvzModificationPermissionLevel: BC.EnumMetadata.permissionLevel.constants.HIDDEN.name,
		jvzEinstufungHistoryViewPermissionLevel: BC.EnumMetadata.permissionLevel.constants.HIDDEN.name
	}
})
;