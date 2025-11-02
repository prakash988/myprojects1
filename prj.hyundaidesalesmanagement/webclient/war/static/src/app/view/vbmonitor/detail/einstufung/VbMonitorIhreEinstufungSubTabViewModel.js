/**
 * Vb monitor Ihre Einstufung sub tab View Model
 *
 * @author solan
 * @since 02-Apr-19
 */
Ext.define('HDSM.view.vbmonitor.detail.einstufung.VbMonitorIhreEinstufungSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.hdsmVbMonitorIhreEinstufungSubTabViewModel',

	formulas: {
		sicherheitsstufeIcon: {
			bind: '{einstufungData.sicherheitsstufeStatus}',
			get: (status) => {
				let icon = '';
				if(status === true){
					icon += '<i class="fa fa-check" aria-hidden="true"></i>'
				}else if(status === false){
					icon += '<i class="fa fa-times" aria-hidden="true"></i>'
				}
				return icon;
			}
		},
		sicherheitsstufeCls: {
			bind: '{einstufungData.sicherheitsstufeStatus}',
			get: (status) => {
				let cls = '';
				if(status === true){
					cls += 'green-status'
				}else if(status === false){
					cls += 'red-status'
				}
				return cls;
			}
		},

	},

	data: {
		activeQuartal: undefined,
		isCheckIsMessung: false
	}
});