/**
 * Remaining Validity Counter
 *
 * @author Vivek.gn
 * @since 25-02-2021
 */
Ext.define('PSAFS.component.customer.RemainingValidityCounter', {
	extend: 'BC.component.form.DisplayField',
	alias: 'widget.psafsRemainingValidityCounter',

	requires: [
		'PSAFS.i18n'
	],

	minWidth: 350,

	fieldLabel: PSAFS.i18n.text.customerDetail.header.CUSTOMERPROTOCOLSTATISTICS_TEXT,

	renderer: function (value, metaData) {
		const valuesLimit = 3;
		let r = '',
			qtip = '';

		if (value) {
			const customerProtocolInfoList = value.customerProtocolInfoList;
			for (let i = 0; i < customerProtocolInfoList.length; i++) {
				r = r + '<div class="' + 'remainingDaysContainerStyle-' + customerProtocolInfoList[i].mandant.id + '">' + customerProtocolInfoList[i].mandantCode + ': ' + (Ext.isEmpty(customerProtocolInfoList[i].lastProtocolRemainingDays) ? '--' : customerProtocolInfoList[i].lastProtocolRemainingDays) + '</div>';
				if(customerProtocolInfoList.length > valuesLimit && (i+1) > (valuesLimit-1)){
					i++;
					r = r + '...';
					break;
				}
			}
			qtip = '<table >';
			for (let i = 0; i < customerProtocolInfoList.length; i++){
				qtip = qtip + '<tr >';
				qtip = qtip + '<td style="width: 100px">' + customerProtocolInfoList[i].mandant.text + '</td><td style="width: 60px; text-align:right">'
					+ (Ext.isEmpty(customerProtocolInfoList[i].lastProtocolRemainingDays) ? '--' : customerProtocolInfoList[i].lastProtocolRemainingDays)
					+ '</td>';
				qtip = qtip + '</tr>';
			}
			qtip = qtip + '</table>';

		}
		return '<div data-qtip="' + Ext.String.htmlEncode(qtip) + '">' + r + '</div>';
	}

});