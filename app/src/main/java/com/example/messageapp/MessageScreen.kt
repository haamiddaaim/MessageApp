@file:OptIn(ExperimentalMaterial3ExpressiveApi::class)

package com.example.messageapp

import androidx.compose.animation.AnimatedVisibilityScope
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SplitButtonDefaults
import androidx.compose.material3.SplitButtonLayout
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.rememberNavController


@Composable
fun SharedTransitionScope.MessageScreen(
    onFabClicked: () -> Unit,
    fabColor: Color,
    textColor: Color,
    animatedVisibilityScope: AnimatedVisibilityScope,

    ) {
    rememberNavController()
    var showDialog1 by remember {
        mutableStateOf(false)
    }
    var showDialog2 by remember {
        mutableStateOf(false)
    }
    var showDialog3 by remember {
        mutableStateOf(false)
    }
    var showDialog4 by remember {
        mutableStateOf(false)
    }
    var inputText by remember {
        mutableStateOf("")
    }
    var inputText2 by remember {
        mutableStateOf("")
    }
    var inputText3 by remember {
        mutableStateOf("")
    }
    var inputText4 by remember {
        mutableStateOf("")
    }

    Scaffold { innerpadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerpadding),
            verticalArrangement = Arrangement.SpaceEvenly,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Button(
                // modifier = Modifier.padding(3.dp),
                onClick = onFabClicked
                // .background(fabColor)
            ) {
                Icon(
                    painter = painterResource(R.drawable.group),
                    contentDescription = null
                )
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    "Create Group".uppercase(),
                )
            }
            //Spacer(modifier = Modifier.width(10.dp))
            Column(
                verticalArrangement = Arrangement.spacedBy(20.dp),

                ) {
                SplitButtonLayout(
                    leadingButton = {
                        SplitButtonDefaults.LeadingButton(
                            onClick = {

                            }
                        ) {
                            Text(text = "1")
                        }
                    },
                    trailingButton = {
                        var checked by remember {
                            mutableStateOf(false)
                        }
                        val rotation by animateFloatAsState(
                            targetValue = if (checked) 180f else 0f
                        )
                        SplitButtonDefaults.TrailingButton(
                            checked = checked,
                            onCheckedChange = {
                                checked = it
                            }
                        ) {
                            Icon(
                                imageVector = ImageVector.vectorResource(R.drawable.baseline_keyboard_arrow_down_24),
                                contentDescription = null,
                                modifier = Modifier
                                    .graphicsLayer {
                                        rotationZ = rotation
                                    })
                            DropdownMenu(
                                expanded = checked,
                                onDismissRequest = {
                                    checked = false
                                }
                            ) {
                                DropdownMenuItem(
                                    text = { Text("Edit Message") },
                                    onClick = {
                                        showDialog1 = true
                                        checked = false

                                    }

                                )
                            }

                        }
                    })

                SplitButtonLayout(
                    leadingButton = {
                        SplitButtonDefaults.LeadingButton(
                            onClick = {

                            }
                        ) {
                            Text(text = "2")
                        }
                    },

                    trailingButton = {
                        var checked by remember {
                            mutableStateOf(false)
                        }
                        val rotation by animateFloatAsState(
                            targetValue = if (checked) 180f else 0f
                        )
                        SplitButtonDefaults.TrailingButton(
                            checked = checked,
                            onCheckedChange = {
                                checked = it
                            }
                        ) {
                            Icon(
                                imageVector = ImageVector.vectorResource(R.drawable.baseline_keyboard_arrow_down_24),
                                contentDescription = null,
                                modifier = Modifier
                                    .graphicsLayer {
                                        rotationZ = rotation
                                    })
                            DropdownMenu(
                                expanded = checked,
                                onDismissRequest = {
                                    checked = false
                                }
                            ) {
                                DropdownMenuItem(
                                    text = { Text("Edit Message") },
                                    onClick = {
                                        showDialog2 = true
                                        checked = false
                                    }
                                )
                            }

                        }
                    })
                SplitButtonLayout(
                    leadingButton = {
                        SplitButtonDefaults.LeadingButton(
                            onClick = {

                            }
                        ) {
                            Text(text = "3")
                        }
                    },

                    trailingButton = {
                        var checked by remember {
                            mutableStateOf(false)
                        }
                        val rotation by animateFloatAsState(
                            targetValue = if (checked) 180f else 0f
                        )
                        SplitButtonDefaults.TrailingButton(
                            checked = checked,
                            onCheckedChange = {
                                checked = it
                            }
                        ) {
                            Icon(
                                imageVector = ImageVector.vectorResource(R.drawable.baseline_keyboard_arrow_down_24),
                                contentDescription = null,
                                modifier = Modifier
                                    .graphicsLayer {
                                        rotationZ = rotation
                                    })
                            DropdownMenu(
                                expanded = checked,
                                onDismissRequest = {
                                    checked = false
                                }
                            ) {
                                DropdownMenuItem(
                                    text = { Text("Edit Message") },
                                    onClick = {
                                        showDialog3 = true
                                        checked = false
                                    }
                                )
                            }

                        }
                    })
                SplitButtonLayout(
                    leadingButton = {
                        SplitButtonDefaults.LeadingButton(
                            onClick = {

                            }
                        ) {
                            Text(text = "4")
                        }
                    },

                    trailingButton = {
                        var checked by remember {
                            mutableStateOf(false)
                        }
                        val rotation by animateFloatAsState(
                            targetValue = if (checked) 180f else 0f
                        )
                        SplitButtonDefaults.TrailingButton(
                            checked = checked,
                            onCheckedChange = {
                                checked = it
                            }
                        ) {
                            Icon(
                                imageVector = ImageVector.vectorResource(R.drawable.baseline_keyboard_arrow_down_24),
                                contentDescription = null,
                                modifier = Modifier
                                    .graphicsLayer {
                                        rotationZ = rotation
                                    })

                        }
                        DropdownMenu(
                            expanded = checked,
                            onDismissRequest = {
                                checked = false
                            }
                        ) {
                            DropdownMenuItem(
                                text = { Text("Edit Message") },
                                onClick = {
                                    showDialog4 = true
                                    checked = false
                                }
                            )
                        }
                    })


            }
        }
    }
    if (
        showDialog1
    ) {
        AlertDialog(
            onDismissRequest = {
                showDialog1 = false
                inputText = ""
            },
            title = {
                Text("Edit Text Message 1")
            },
            text = {

                TextField(
                    value = inputText,
                    onValueChange = { inputText = it },
                    label = {
                        Text("Enter Text")
                    },
                    singleLine = true
                )
                // Text("this is the main message area of the dialog")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showDialog1 = false
                      //  inputText = ""
                    }
                ) {
                    Text("Set")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        showDialog1 = false
                        inputText = ""

                    }
                ) {
                    Text("Cancel")

                }
            }
        )
    }
    if (
        showDialog2
    ) {
        AlertDialog(
            onDismissRequest = {
                showDialog2 = false
                inputText2 = ""
            },
            title = {
                Text("Edit Text Message 2")
            },
            text = {

                TextField(
                    value = inputText2,
                    onValueChange = { inputText2 = it },
                    label = {
                        Text("Enter Text")
                    },
                    singleLine = true
                )
                // Text("this is the main message area of the dialog")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showDialog2 = false
                       // inputText2 = ""
                    }
                ) {
                    Text("Set")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        showDialog2 = false
                        inputText2 = ""
                    }
                ) {
                    Text("Cancel")
                }
            }
        )
    }
    if (
        showDialog3
    ) {
        AlertDialog(
            onDismissRequest = {
                showDialog3 = false
                inputText3 = ""
            },
            title = {
                Text("Edit Text Message 3")
            },
            text = {

                TextField(
                    value = inputText3,
                    onValueChange = { inputText3 = it },
                    label = {
                        Text("Enter Text")
                    },
                    singleLine = true
                )
                // Text("this is the main message area of the dialog")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showDialog3 = false
                       // inputText3 = ""
                    }
                ) {
                    Text("Set")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        showDialog3 = false
                        inputText3 = ""
                    }
                ) {
                    Text("Cancel")
                }
            }
        )
    }
    if (
        showDialog4
    ) {
        AlertDialog(
            onDismissRequest = {
                showDialog4 = false
                inputText4 = ""
            },
            title = {
                Text("Edit Text Message 4")
            },
            text = {

                TextField(
                    value = inputText4,
                    onValueChange = { inputText4 = it },
                    label = {
                        Text("Enter Text")
                    },
                    singleLine = true
                )
                // Text("this is the main message area of the dialog")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showDialog4 = false
                       // inputText4 = ""
                    }
                ) {
                    Text("Set")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        showDialog4 = false
                    }
                ) {
                    Text("Cancel")
                }
            }
        )
    }

}



