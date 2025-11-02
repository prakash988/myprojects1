/**
 * Vb Monitor detail body view model
 *
 * @author juraj.mosko
 * @since 02.04.2019
 */
Ext.define('HDSM.view.vbmonitor.detail.VbMonitorDetailBodyViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.hdsmVbMonitorDetailBodyViewModel',

	requires: [
		'BC.EnumMetadata'
	],

	formulas: {
		hasVbMonitorData: {
			bind: '{einstufungData}',
			get: (einstufungData) => {
				return !!einstufungData;
			}
		},

		vbMonitorDataBehavior: {
			bind: '{hasVbMonitorData}',
			get: (hasVbMonitorData) => {
				let permissionLevel;
				if (hasVbMonitorData) {
					permissionLevel = BC.EnumMetadata.permissionLevel.constants.ENABLED.name;
				} else {
					permissionLevel = BC.EnumMetadata.permissionLevel.constants.HIDDEN.name;
				}
				return permissionLevel;
			}
		},

		vbMonitorDataMessageBehavior: {
			bind: '{vbMonitorDataMessage}',
			get: (vbMonitorDataMessage) => {
				let permissionLevel;
				if (vbMonitorDataMessage) {
					permissionLevel = BC.EnumMetadata.permissionLevel.constants.ENABLED.name;
				} else {
					permissionLevel = BC.EnumMetadata.permissionLevel.constants.HIDDEN.name;
				}
				return permissionLevel;
			}
		}
	},

	data: {
		vbMonitorDataMessage: undefined,
		einstufungData: null
	}
});