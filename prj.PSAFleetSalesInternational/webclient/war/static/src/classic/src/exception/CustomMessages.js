/**
 * Custom Messages
 *
 * @author petr.darbujan
 * @since 11.03.2021
 */
Ext.define('PSAFS.exception.CustomMessages', {


	requires: [
		'PSAFS.i18n'
	],

	uses: [
		'BC.utils.DateUtils',
		'BC.utils.ExceptionUtils',
		'BC.utils.MessageUtils',
		'BC.utils.RecordUtils'
	],

	singleton: true,

	registerCustomMessage: function () {

		// CAR_MODEL_OVERLAPPING
		BC.utils.ExceptionUtils.registerCustomMessage(
			PSAFS.EnumMetadata.exception.ExceptionCustomMessageType.constants.CAR_MODEL_OVERLAPPING.name,

			/** @param {BC.request.RequestResponseOTO} requestResponse */
			function (requestResponse) {
				const getDate = function (serverDate) {
					return BC.utils.DateUtils.formatDate(serverDate, BC.utils.DateUtils.formats.DATE_ONLY);
				}

				/** @param {PSAFS.exception.car.CarModelOverlappingExceptionDataOTO} customMessageData}customMessageData */
				const customMessageData = requestResponse.customMessageData;

				let msg = '<div style="margin-left: 16px;">' + customMessageData.message + '</br></br>';

				for (let i = 0; i < customMessageData.periodList.length; i++) {
					if (customMessageData.periodList.length > 1) {
						msg += '<div style="margin-bottom: 2px;">' + Ext.String.format(
							PSAFS.i18n.text.exception.customMessage.carModelOverlapping.IN_THE_PERIOD_FROM_0_TO_1,
							getDate(customMessageData.periodList[i].startDate), getDate(customMessageData.periodList[i].endDate)
						) + '</div>';
					}

					msg += '<div style="font-weight: bold;">';
					let carModelList = customMessageData.periodList[i].carModelList;
					for (let j = 0; j < carModelList.length; j++) {
						if (carModelList[j].startDate && carModelList[j].endDate) {
							msg += '<div style="float: right; margin-right: 40px;">' + getDate(carModelList[j].startDate) + ' - ' + getDate(carModelList[j].endDate) + '</div>';
						}
						msg += '<div>- ' + carModelList[j].carModelCode + ' - ' + carModelList[j].carModelName + '</div>';
					}
					msg += '</div>';
					msg += '</br>';
				}

				msg += customMessageData.suggestion + '</div>';

				BC.utils.MessageUtils.showMsgBox({
					msg: msg,
					type: BC.utils.RecordUtils.idOf(requestResponse.responseType)
				})
			}
		);

		// CAR_MODEL_SET_OVERLAPPING
		BC.utils.ExceptionUtils.registerCustomMessage(
			PSAFS.EnumMetadata.exception.ExceptionCustomMessageType.constants.CAR_MODEL_SET_OVERLAPPING.name,

			/** @param {BC.request.RequestResponseOTO} requestResponse */
			function (requestResponse) {
				/** @type {PSAFS.exception.car.CarModelSetOverlappingExceptionDataOTO}  */
				const customMessageData = requestResponse.customMessageData;

				let msg = '<div style="margin-left: 16px;">' + customMessageData.message + '</br></br>';

				for (let i = 0; i < customMessageData.carModelSetList.length; i++) {
					msg += '<div style="font-weight: bold;">' + customMessageData.carModelSetList[i].carModelSetCode + ' - ' + customMessageData.carModelSetList[i].carModelSetName + '</div>';
				}
				msg += '</br>';

				msg += customMessageData.suggestion + '</div>';

				BC.utils.MessageUtils.showMsgBox({
					msg: msg,
					type: BC.utils.RecordUtils.idOf(requestResponse.responseType)
				})
			}
		);

		// PROTOCOL RELEASING
		BC.utils.ExceptionUtils.registerCustomMessage(
			PSAFS.EnumMetadata.exception.ExceptionCustomMessageType.constants.PROTOCOL_RELEASING.name,

			/** @param {BC.request.RequestResponseOTO} requestResponse */
			function (requestResponse) {
				/** @type {PSAFS.exception.protocol.ProtocolReleasingExceptionDataOTO}  */
				const customMessageData = requestResponse.customMessageData;

				let msg = '<div style="margin-left: 16px;">' + customMessageData.message + '</br>';
				msg += "<ul>";
				for (let i = 0; i < customMessageData.problemList.length; i++) {
					msg += '<li>' + customMessageData.problemList[i] + '</li>';
				}
				msg += "</ul></div>";


				BC.utils.MessageUtils.showMsgBox({
					msg: msg,
					title: customMessageData.title,
					type: BC.utils.RecordUtils.idOf(requestResponse.responseType)
				})
			}
		);
	}
});
