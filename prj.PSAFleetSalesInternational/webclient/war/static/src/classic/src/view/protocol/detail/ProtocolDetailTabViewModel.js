/**
 * Protocol Detail Tab ViewModel
 *
 * @author priyanka.khatawate
 * @since 30-09-2020
 */
Ext.define('PSAFS.view.protocol.detail.ProtocolDetailTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsProtocolDetailTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.data.Store',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'Ext.data.proxy.Memory',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.ProtocolDetailOTOModel',
		'PSAFS.modelGen.protocol.base.ProtocolStateOTOModel'
	],


	formulas: {
		tabTitle: {
			bind: '{protocolRecord.' + PSAFS.modelGen.protocol.ProtocolDetailOTOModel.metadata.protocolCode.name + '}',
			get: function (value) {
				return (value)
					? value
					: PSAFS.i18n.text.NEW_PROTOCOL;
			}
		},

		protocolDeletePermission: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			'protocolRecord.' + PSAFS.modelGen.protocol.ProtocolDetailOTOModel.metadata.protocolDeletionPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		),

		protocolStateModificationVisibility: {
			bind: '{protocolRecord.' + PSAFS.modelGen.protocol.ProtocolDetailOTOModel.metadata.protocolStateModificationPermissionLevel.name + '}',
			get: function (value) {
				return (BC.utils.BehaviorUtils.isEnabled(value));
			}
		},

		protocolStateButtonText: {
			bind: '{protocolRecord.' + PSAFS.modelGen.protocol.ProtocolDetailOTOModel.metadata.protocolState.name + '}',
			get: function (value) {
				if (value && value.hasOwnProperty('text')) {
					return value.text;
				} else {
					return '';
				}
			}
		}
	},

	data: {
		protocolId: null,
		customerId: null,   //required for "create" mode
		protocolRequestId: null, //to activate a particular protocolRequest-subTab directly
		tabMode: BC.utils.BehaviorUtils.modes.view,
		defaultActiveTab: undefined,
		//------------------------------------------------------------------------------
		protocolRecord: null,
		//for Bonus Payment Browse Sub tab---------------
		bonusId: null,
		/** @private {Boolean} the message list should be shown only once (PSAFSI-3376: When you open protocol detail for first time) */
		showMessageList: true
	}
});