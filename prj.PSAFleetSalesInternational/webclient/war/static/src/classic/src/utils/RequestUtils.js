/**
 * PSAFS.utils.RequestUtils
 *
 * @author Sreeraj Rajappan
 * @since 16-02-2018
 */
Ext.define('PSAFS.utils.RequestUtils', {

	requires: [
		'BC.EnumMetadata',
		'BC.component.ProgressContainer',
		'BC.i18n',
		'BC.utils.RequestUtils',
		'Ext.util.TaskManager'
	],

	singleton: true,
	/**
	 * Sends a request to the server to start this process asynchronously. That means, we check a
	 * process status continously in a given interval and update the default progress bar or invoked a
	 * given callback function. The following structure describes a given response data getting
	 * information about the process status:
	 *
	 * <pre>
	 * {
	 * 	data : Object, // a general object holding any additional information from the process
	 * 	estimatedTime : Long, // time in seconds to the end
	 *  elapsedTime : Long, // time in seconds from the start
	 * 	message : String, // a simple message shown in the progress bar
	 * 	progress : Integer, // number between 0 and 100. How long is the process.
	 * 	processState : Enum // state of the process (ready_to_run, running, failed, canceled, finished, ...)
	 * }
	 * </pre>
	 *
	 *
	 * @param {Object} aConfig object with config properties. Example with data types:
	 *
	 * <pre>
	 * {
	 * 	params : Object, // [required] parameters for init request. If parameter processId is defined then init request isn't called and reading process is run directly.
	 *  url : String/Object, // [required]
	 *  tContext : String, // [required] transactional context of requests
	 *  timeOut : Number, // [optional] defaults to constant BC.CmpConst.timeout.AJAX
	 *  renderToEl : Ext.Element, // [optional] defaults to document body
	 *  timeOnSameLine : Boolean, // [optional] time info will be on the same line as a text, otherwise new line (default)
	 *  processScope : String, // [optional] a named scope of the process to be start (all processes in this scope can be canceled)
	 *  rootDataScope : String, // [optional] scope name of root data to populate a progress bar with the same name
	 *  processName : String, // [optional] process name (displayed above progress bar as a part of default status texts like processRunningText, processInitText)
	 *  processText : String, // [optional] the only one default single text shown over progress during the whole process
	 *  processInitText : String, // [optional] default text shown over progress during initialization of this process
	 *  processRunningText : String, // [optional] default text shown over progress during running of this process
	 *  processDoneText : String, // [optional] default text shown over progress after this process is done
	 *  processInitProgressText : String, // [optional] default text shown inside progress during initialization of this process
	 *  processTitle : String, // [optional] default dialog title during this process
	 *  initCallbackFn : Function // [optional] a callback function invoked after an init response is returned
	 *  refreshCallbackFn : Function // [optional] a callback function invoked after a refresh response is returned
	 *  finishCallbackFn : Function // [optional] a callback function invoked after a last response is returned
	 *  statusInterval : Number, // [optional] indicates a time in millis between two status queries (default to 1000)
	 *  refreshType : String // [optional] one of the three values: wait, progress or none. Default to wait.
	 *  progressCnt : BC.component.ProgressContainer // [optional] progress container instance
	 *  width : Number // [optional] progress box width (processed only for default MsgBox dialogs, not for BC.component.ProgressContainer)
	 *  progressCntMap : Object // [optional] map of progress container wrappers with names. Main progress bar must be named as 'ROOT'.
	 *  				Each wrapper has following structure:
	 *  	{
	 *  		progressCnt : BC.component.ProgressContainer,
	 *  		refreshType : String, // one of the three values: wait, progress or none. Default to wait.
	 *  		processName : String, // process name
	 *  		processText : String, // the only one single text shown over progress during the whole process
	 *  		processInitText : String, // text shown over progress during initialization of this process
	 *  		processRunningText : String, // text show over progress during running of this process
	 *  		processDoneText : String, // default text shown over progress after this process is done
	 *  		processInitProgressText : String, // text shown inside progress during initialization of this process
	 *  		processTitle : String, // dialog title during this process
	 *  		width : Number // [optional] progress box width (processed only for default MsgBox dialogs, not for BC.component.ProgressContainer)
	 *  	}
	 * }
	 * requestConfig : Object // [optional] a config object that will be sent to the initial AJAX request
	 *        // example
	 *        requestConfig : { method : 'POST' } // this ensures that the initial AJAX request uses POST, which is useful for cases with huge initial setup (such as exports of grids with 50+ columns)
	 * </pre>
	 *
	 */
	sendProcessAsyncRequest: function (aConfig) {

		// init map of progress container wrappers
		var progressCntMap;
		if (Ext.isEmpty(aConfig.progressCntMap)) {
			progressCntMap = {
				ROOT: {
					progressCnt: aConfig.progressCnt,
					refreshType: aConfig.refreshType,
					width: aConfig.width
				}
			};
		}
		else {
			progressCntMap = aConfig.progressCntMap;
		}

		// init each wrapper
		for (var progressCntName in progressCntMap) {
			var progressCntItem = progressCntMap[progressCntName];

			progressCntItem.refreshType = progressCntItem.refreshType || aConfig.refreshType || 'wait';
			progressCntItem.useProgressBar = progressCntItem.refreshType !== 'none';
			progressCntItem.processState = BC.EnumMetadata.processState.constants.READY_TO_RUN.name;
			progressCntItem.progress = 0;
			progressCntItem.elapsedTime = 0;
			progressCntItem.estimatedTime = undefined;

			// we mask whole application during a document generation and download process
			if (progressCntItem.useProgressBar) {
				// set progress container
				var isProgressCntAsDefaultMsgBox = false;
				if (Ext.isEmpty(progressCntItem.progressCnt)) {
					progressCntItem.progressCnt = BC.MessageBox.getInstance(aConfig.renderToEl);
					isProgressCntAsDefaultMsgBox = true;
				}

				progressCntItem.timeOnSameLine = progressCntItem.timeOnSameLine || aConfig.timeOnSameLine;
				progressCntItem.processText = progressCntItem.processText || aConfig.processText;
				progressCntItem.processInitProgressText = progressCntItem.processInitProgressText || aConfig.processInitProgressText
					|| BC.i18n.text.common.msg.generationInitializing.TEXT;
				progressCntItem.processTitle = progressCntItem.processTitle || aConfig.processTitle || BC.i18n.text.common.dlg.docGeneration.TITLE;
				progressCntItem.processName = progressCntItem.processName || aConfig.processName || BC.i18n.text.common.msg.processName.TEXT;
				progressCntItem.processInitText = progressCntItem.processInitText || aConfig.processInitText || progressCntItem.processText
					|| Ext.String.format(BC.i18n.text.common.msg.processInit.TEXT, progressCntItem.processName);
				progressCntItem.processRunningText = (progressCntItem.processRunningText || aConfig.processRunningText
					|| progressCntItem.processText || Ext.String.format(BC.i18n.text.common.msg.processRunning.TEXT, progressCntItem.processName));
				progressCntItem.processDoneText = (progressCntItem.processDoneText || aConfig.processDoneText || progressCntItem.processText || Ext.String
					.format(BC.i18n.text.common.msg.processDone.TEXT, progressCntItem.processName));

				// show initilization progress bar text
				var pInitText = BC.utils.RequestUtils.addTimeInfo(progressCntItem.processInitText, 0, undefined, aConfig.timeOnSameLine);

				if (isProgressCntAsDefaultMsgBox) {
					/*
					 * default MsgBox progress dialog was created, we can call its native method with
					 * configruration object. There is dynamic support for 'width'.
					 */
					progressCntItem.progressCnt.progress({
						title: progressCntItem.processTitle,
						width: progressCntItem.width,
						msg: pInitText,
						progress: true,
						progressText: progressCntItem.processInitProgressText
					});
				}
				else {
					/*
					 * 'progressCnt' was passed by programmer (this should be instance of
					 * BC.component.ProgressContainer and it does not support configuration parameters). There
					 * is no dynamic support for 'width'. You have to configure it at creation time.
					 */
					progressCntItem.progressCnt.progress(progressCntItem.processTitle, pInitText, progressCntItem.processInitProgressText);
				}
			}
		}

		/*
		 * Update progress container of a process, which is currently running or finished. Otherwise do
		 * nothing.
		 */
		var updateProgress = function (progressCntName, data) {
			var item = progressCntMap[progressCntName];
			if (Ext.isDefined(item)) {

				if (item.progressCnt.isDestroyed) {
					throw 'destroyed';
				}

				if (item.useProgressBar) {
					var wasReadyToRun = item.processState === BC.EnumMetadata.processState.constants.READY_TO_RUN.name;
					var wasRunning = item.processState === BC.EnumMetadata.processState.constants.RUNNING.name;
					var isRunning = data.processState === BC.EnumMetadata.processState.constants.RUNNING.name;
					var isReadyToRun = data.processState === BC.EnumMetadata.processState.constants.READY_TO_RUN.name;
					if ((isRunning || wasRunning || wasReadyToRun) && !isReadyToRun) {

						item.progress = data.progress;
						item.elapsedTime = data.elapsedTime;
						item.estimatedTime = data.estimatedTime;

						// update text above progress bar
						var textToUpdate;
						var textStatus;
						if (isRunning) {
							textToUpdate = item.processRunningText;
						}
						else {
							// only FINISHED status
							textToUpdate = item.processDoneText;
							textStatus = BC.component.ProgressContainer.prototype.textStatus.SUCCESS;
						}
						textToUpdate = BC.utils.RequestUtils.addTimeInfo(textToUpdate, data.elapsedTime, data.estimatedTime, item.timeOnSameLine);

						// run wait in case of waiting progress bar
						if (item.refreshType === 'wait') {
							item.progressCnt.wait(textToUpdate, item.processTitle, {
								interval: 100,
								increment: 100
							});
						}

						item.progressCnt.updateText(textToUpdate, textStatus);

						// update progress bar text
						if (Ext.isString(data.message)) {
							item.progressCnt.updateProgressText(data.message);
						}

						// update progress and message (if defined), or message only (if defined)
						if (Ext.isNumber(data.progress)) {
							// update progress line for progress bars or waiting bars iff process is done
							if (item.refreshType === 'progress' || data.progress === 100) {
								var msg = data.message || (data.progress + '%');
								item.progressCnt.updateProgress(data.progress / 100.0, msg);
							}
						}

					}
					item.processState = data.processState;
				}
			}
		};

		// hide all progress containers
		var hideProgress = function () {
			for (var progressCntName in progressCntMap) {
				var item = progressCntMap[progressCntName];
				if (item && item.useProgressBar) {
					item.progressCnt.hide();
				}
			}
		};

		// remove processId from scope of processes
		var removeProcessIdFromScope = function (processScope, processId) {
			if (processScope && processId) {
				var list = BC.util.RequestUtils.processScopeList.get(processScope) || [];
				Ext.Array.remove(list, processId);
				BC.util.RequestUtils.processScopeList.replace(processScope, list);
			}
		};

		// add processId to scope of processes
		var addProcessIdToScope = function (processScope, processId) {
			if (processScope && processId) {
				var list = BC.util.RequestUtils.processScopeList.get(processScope) || [];
				Ext.Array.push(list, processId);
				BC.util.RequestUtils.processScopeList.replace(processScope, list);
			}
		};

		// finish logic of a process (FAILED, CANCELED, FINISHED)
		var finishProcess = function (success, result, finishCallbackFn) {

			hideProgress();
			if (finishCallbackFn) {
				finishCallbackFn(result, success, result.processState);
			}

			if (!success) {
				for (var progressCntName in progressCntMap) {
					var item = progressCntMap[progressCntName];
					if (item.processState === BC.EnumMetadata.processState.constants.RUNNING.name) {
						if (item.refreshType === 'wait' || Ext.isEmpty(item.progress) || item.progress === 0) {
							item.progressCnt.updateProgress(0, '0%');
						}
					}
					else if (item.processState === BC.EnumMetadata.processState.constants.READY_TO_RUN.name) {
						item.progressCnt.updateProgress(0, '0%');
					}
					item.progressCnt.updateText(BC.utils.RequestUtils.addTimeInfo(Ext.String.format(BC.i18n.text.common.msg.processFailed.TEXT,
						item.processName), item.elapsedTime, item.estimatedTime, item.timeOnSameLine),
						BC.component.ProgressContainer.prototype.textStatus.FAILURE);
				}
			}
		};

		var callbackProcessTask = function (result, success) {
			if (success) {
				/*
				 * NPTASK martin.princ 17. 12. 2014 9:30:17 JSLIB-19 Check when is filled "result" in data
				 * in response. Whether is initCallbackFn managed by BL according to the "result" filling.
				 * Discusse with BL. Check the code how is the property used now a fixed problem places.
				 */
				if (aConfig.initCallbackFn && !Ext.isEmpty(result.data.result)) {
					aConfig.initCallbackFn(result.data.result); // invoke callback with init data
				}

				var pId = result.data.processId;

				// add process to scope
				addProcessIdToScope(aConfig.processScope, pId);

				var params = {
					processId: pId
				};
				var task = Ext.TaskManager.start({
					run: function () {
						BC.utils.RequestUtils
							.ajax({
								url: 'process/readProcess.json',
								params: params,
								context: {
									mandantContext: BC.userContext
								}
							})
							.then(function (result) {
									var data = result.data;

									if (result.success && data) {
										if (Ext.isEmpty(data.processState) || data.processState === BC.EnumMetadata.processState.constants.READY_TO_RUN.name) {
											return;
										}

										/* process is in RUNNING or FINISHED state */

										try {
											// update all progress bars from given data
											updateProgress(aConfig.rootDataScope || 'ROOT', data);
											for (var subtaskName in data.subtasks) {
												updateProgress(subtaskName, data.subtasks[subtaskName]);
											}
										}
										catch (e) {
											if (e === 'destroyed') {
												// stop the process when update failed
												Ext.TaskManager.stop(task);
												return;
											}
										}

										// invoke callback while the process is running
										if (aConfig.refreshCallbackFn) {
											aConfig.refreshCallbackFn(result.data);
										}

										// repeat while running
										if (data.processState === BC.EnumMetadata.processState.constants.RUNNING.name) {
											return;
										}
									}

									/* process is in FINISHED, CANCELED or FAILED state */

									Ext.TaskManager.stop(task); // stop the process once it's not running

									// remove process from scope
									removeProcessIdFromScope(aConfig.processScope, pId);

									// invoke finish logic once the process isn't running (any of other states)
									finishProcess(success, (result || {}).data, aConfig.finishCallbackFn);
								}
							)
							.done();
					},
					interval: aConfig.statusInterval || 1000
				});
			}
			else {
				// invoke finish logic once the response failed
				finishProcess(success, (result || {}).data, aConfig.finishCallbackFn);
			}
		};

		if (aConfig.params && !Ext.isEmpty(aConfig.params.processId)) {
			var dummyResult = {};
			dummyResult.data = {};
			dummyResult.data.processId = aConfig.params.processId;
			callbackProcessTask(dummyResult, true);
		}
		else {
			BC.utils.RequestUtils
				.ajax({
					url: aConfig.url,
					params: aConfig.params,
					context: {
						mandantContext: BC.userContext
					}
				})
				.then(function (result) {
						if (result.success) {
							callbackProcessTask(result, true);
						}
					}
				)
				.done();
		}

	}
});