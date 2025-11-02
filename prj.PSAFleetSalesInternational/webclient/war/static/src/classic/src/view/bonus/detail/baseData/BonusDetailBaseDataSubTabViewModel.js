/**
 * Bonus Detail Base Data Sub Tab View Model
 *
 * @author bretislav.kindl
 * @since 04.08.2021
 */
Ext.define('PSAFS.view.bonus.detail.baseData.BonusDetailBaseDataSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsBonusDetailBaseDataSubTabViewModel',

	requires: [
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'Ext.data.proxy.Memory',
		'PSAFS.modelGen.system.AreaAssigmentOTOModel',
		'PSAFS.modelGen.system.MandantKeyValueOTOModel'
	],

	stores: {
		mandantStore: {
			type: 'bcKeyValueStore',
			url: 'bonus/readAvailableMandantList.json',
			model: 'PSAFS.modelGen.system.MandantKeyValueOTOModel',
			proxy: {
				extraParams: {
					marketId: '{bonusBaseData.market.id}',
				}
			},
			tContext: '{tContext}'
		},

		bonusOwnerStore: {
			type: 'bcKeyValueStore',
			url: 'bonus/readAvailableBonusOwnerAreaList.json',
			model: 'PSAFS.modelGen.system.AreaAssigmentOTOModel',
			proxy: {
				extraParams: {
					marketId: '{bonusBaseData.market.id}',
					mandantId: '{bonusBaseData.mandant.id}',
					bonusPerimeter: '{bonusBaseData.bonusPerimeter}',
					bonusId: '{bonusBaseData.bonusId}'
				}
			},
			tContext: '{tContext}'
		},

		bonusStateStore: {
			type: 'bcKeyValueStore',
			url: 'bonus/readAvailableBonusStateList.json',
			proxy: {
				extraParams: {
					bonusId: '{bonusBaseData.bonusId}',
					bonusOwnerAreaId: '{bonusBaseData.bonusOwnerArea.id}',
					bonusType: '{bonusBaseData.bonusType}'
				}
			},
			tContext: '{tContext}'
		},

		bonusRecipientTypeStore: {
			type: 'bcKeyValueStore',
			proxy: {
				type: 'memory'
			}
		}
	},

	data: {
		/* bonusId: is located in parent VM */
		subTabMode: BC.utils.BehaviorUtils.modes.view,

		//---------------------------------------------------------------------------
		/** @type{PSAFS.bonus.base.BonusBaseDataOTO | null} */
		bonusBaseData: null,
	}
});